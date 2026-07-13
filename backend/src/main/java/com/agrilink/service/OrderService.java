package com.agrilink.service;

import com.agrilink.dto.OrderRequest;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final BuyerRepository buyerRepository;
    private final FarmerRepository farmerRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OtpVerificationRepository otpRepository;
    private final DeliveryTrackingRepository deliveryTrackingRepository;
    private final AdminEarningsRepository adminEarningsRepository;
    private final EmailService emailService;
    private final InvoiceService invoiceService;

    @Transactional
    public Order placeOrder(OrderRequest request, String buyerEmail) {
        Buyer buyer = getBuyerByEmail(buyerEmail);

        if (request.getItems().isEmpty()) {
            throw new RuntimeException("Order must have at least one item");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;
        Farmer farmer = null;

        for (OrderRequest.OrderItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemReq.getProductId()));

            if (product.getStatus() != Product.ProductStatus.ACTIVE) {
                throw new RuntimeException("Product is not available: " + product.getName());
            }
            if (product.getAvailableQuantity() < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock for: " + product.getName());
            }

            if (farmer == null) farmer = product.getFarmer();

            double itemTotal = product.getPrice() * itemReq.getQuantity();
            totalAmount += itemTotal;

            orderItems.add(OrderItem.builder()
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .unitPrice(product.getPrice())
                    .totalPrice(itemTotal)
                    .productName(product.getName())
                    .productUnit(product.getUnitOfMeasure())
                    .build());
        }

        String orderNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Order order = Order.builder()
                .orderNumber(orderNumber)
                .buyer(buyer)
                .farmer(farmer)
                .totalAmount(totalAmount)
                .deliveryAddress(request.getDeliveryAddress())
                .notes(request.getNotes())
                .status(Order.OrderStatus.PENDING)
                .paymentStatus(Order.PaymentStatus.PENDING)
                .build();

        order = orderRepository.save(order);

        for (int i = 0; i < orderItems.size(); i++) {
            OrderItem item = orderItems.get(i);
            item.setOrder(order);
            orderItemRepository.save(item);

            Product product = item.getProduct();
            product.setAvailableQuantity(product.getAvailableQuantity() - item.getQuantity());
            if (product.getAvailableQuantity() == 0) {
                product.setStatus(Product.ProductStatus.OUT_OF_STOCK);
            }
            productRepository.save(product);
        }

        cartRepository.deleteByBuyer(buyer);
        addTrackingEntry(order, Order.OrderStatus.PENDING, "Order placed successfully");

        emailService.sendOrderConfirmation(buyer.getUser().getEmail(),
                buyer.getUser().getFullName(), orderNumber, totalAmount);
        emailService.sendNewOrderAlert(farmer.getUser().getEmail(),
                farmer.getUser().getFullName(), orderNumber);

        buyer.setTotalOrders(buyer.getTotalOrders() + 1);
        buyerRepository.save(buyer);

        return order;
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, Order.OrderStatus newStatus, String updatedBy) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(newStatus);
        order = orderRepository.save(order);
        addTrackingEntry(order, newStatus, "Status updated to " + newStatus.name());

        if (newStatus == Order.OrderStatus.IN_TRANSIT) {
            generateDeliveryOtp(order);
        }

        if (newStatus == Order.OrderStatus.DELIVERED) {
            order.setDeliveredAt(LocalDateTime.now());
            orderRepository.save(order);
            Farmer farmer = order.getFarmer();
            farmer.setTotalOrders(farmer.getTotalOrders() + 1);
            farmer.setTotalEarnings(farmer.getTotalEarnings() + order.getTotalAmount());
            farmerRepository.save(farmer);
        }

        emailService.sendDeliveryStatusUpdate(
                order.getBuyer().getUser().getEmail(),
                order.getBuyer().getUser().getFullName(),
                order.getOrderNumber(),
                newStatus.name()
        );

        return order;
    }

    @Transactional
    public Order cancelOrder(Long orderId, String reason, String buyerEmail) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getBuyer().getUser().getEmail().equals(buyerEmail)) {
            throw new RuntimeException("Unauthorized to cancel this order");
        }
        if (order.getStatus() != Order.OrderStatus.PENDING) {
            throw new RuntimeException("Order can only be cancelled when in PENDING status");
        }

        order.setStatus(Order.OrderStatus.CANCELLED);
        order.setCancelledAt(LocalDateTime.now());
        order.setCancellationReason(reason);
        order = orderRepository.save(order);

        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setAvailableQuantity(product.getAvailableQuantity() + item.getQuantity());
            // Only reactivate if it was out of stock — don't override DELETED or SUSPENDED
            if (product.getStatus() == Product.ProductStatus.OUT_OF_STOCK) {
                product.setStatus(Product.ProductStatus.ACTIVE);
            }
            productRepository.save(product);
        }

        addTrackingEntry(order, Order.OrderStatus.CANCELLED, "Order cancelled: " + reason);
        return order;
    }

    @Transactional
    public boolean verifyDeliveryOtp(Long orderId, String otp) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == Order.OrderStatus.DELIVERED) {
            throw new RuntimeException("Order is already delivered");
        }

        OtpVerification otpVerification = otpRepository
                .findByOrderIdAndTypeAndIsUsedFalse(orderId, OtpVerification.OtpType.DELIVERY_VERIFICATION)
                .orElseThrow(() -> new RuntimeException("No active OTP found for this order"));

        if (otpVerification.isExpired()) {
            generateDeliveryOtp(order);
            throw new RuntimeException("OTP expired. A new OTP has been sent to your email.");
        }
        if (!otpVerification.getOtp().equals(otp)) {
            throw new RuntimeException("Incorrect OTP");
        }

        otpVerification.setIsUsed(true);
        otpRepository.save(otpVerification);
        updateOrderStatus(orderId, Order.OrderStatus.DELIVERED, "delivery-agent");
        invoiceService.generateInvoice(order);

        // Record confirmed payment in admin earnings (only once per order)
        if (!adminEarningsRepository.existsByOrderId(order.getId())) {
            adminEarningsRepository.save(AdminEarnings.builder()
                    .order(order)
                    .orderNumber(order.getOrderNumber())
                    .amount(order.getTotalAmount())
                    .buyerEmail(order.getBuyer().getUser().getEmail())
                    .farmerName(order.getFarmer().getFarmName())
                    .paymentId(order.getPaymentId())
                    .confirmedAt(LocalDateTime.now())
                    .build());
            log.info("Admin earnings recorded for order {} — ₹{}", order.getOrderNumber(), order.getTotalAmount());
        }

        // Send payment success email to buyer after delivery is confirmed via OTP
        emailService.sendPaymentSuccess(
                order.getBuyer().getUser().getEmail(),
                order.getBuyer().getUser().getFullName(),
                order.getOrderNumber(),
                order.getTotalAmount()
        );

        return true;
    }

    public Page<Order> getBuyerOrders(String buyerEmail, int page, int size) {
        Buyer buyer = getBuyerByEmail(buyerEmail);
        return orderRepository.findByBuyerOrderByCreatedAtDesc(buyer, PageRequest.of(page, size));
    }

    public Order getOrderById(Long orderId, String requesterEmail) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        // Allow buyer who owns the order or any admin
        User user = userRepository.findByEmail(requesterEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (user.getRole() != com.agrilink.entity.User.Role.ADMIN
                && !order.getBuyer().getUser().getEmail().equals(requesterEmail)) {
            throw new RuntimeException("Unauthorized to view this order");
        }
        return order;
    }

    public Page<Order> getFarmerOrders(String farmerEmail, int page, int size) {
        Farmer farmer = getFarmerByEmail(farmerEmail);
        return orderRepository.findByFarmerOrderByCreatedAtDesc(farmer, PageRequest.of(page, size));
    }

    public List<DeliveryTracking> getOrderTracking(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return deliveryTrackingRepository.findByOrderOrderByCreatedAtAsc(order);
    }

    @Transactional
    public void resendDeliveryOtp(Long orderId, String buyerEmail) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        if (!order.getBuyer().getUser().getEmail().equals(buyerEmail)) {
            throw new RuntimeException("Unauthorized");
        }
        if (order.getStatus() != Order.OrderStatus.IN_TRANSIT) {
            throw new RuntimeException("OTP can only be resent for orders that are in transit");
        }
        if (order.getStatus() == Order.OrderStatus.DELIVERED) {
            throw new RuntimeException("Order is already delivered");
        }
        generateDeliveryOtp(order);
    }

    private void generateDeliveryOtp(Order order) {
        otpRepository.invalidateAllOtpsForUser(
                order.getBuyer().getUser().getEmail(),
                OtpVerification.OtpType.DELIVERY_VERIFICATION);

        String otp = String.format("%06d", new SecureRandom().nextInt(1000000));
        otpRepository.save(OtpVerification.builder()
                .userEmail(order.getBuyer().getUser().getEmail())
                .orderId(order.getId())
                .otp(otp)
                .type(OtpVerification.OtpType.DELIVERY_VERIFICATION)
                .expiresAt(LocalDateTime.now().plusHours(48))
                .build());

        log.info("Generated delivery OTP for order {} and buyer {}", order.getOrderNumber(), order.getBuyer().getUser().getEmail());
        emailService.sendDeliveryOtp(
                order.getBuyer().getUser().getEmail(),
                order.getBuyer().getUser().getFullName(),
                otp, order.getOrderNumber());
    }

    private void addTrackingEntry(Order order, Order.OrderStatus status, String description) {
        deliveryTrackingRepository.save(DeliveryTracking.builder()
                .order(order).status(status).description(description).build());
    }

    private Buyer getBuyerByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));
        return buyerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Buyer profile not found"));
    }

    private Farmer getFarmerByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));
        return farmerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Farmer profile not found"));
    }
}
