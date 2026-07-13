package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import com.agrilink.service.EmailService;
import com.agrilink.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class PaymentController {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final BuyerRepository buyerRepository;
    private final EmailService emailService;
    private final InvoiceService invoiceService;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    // ===== CREATE PAYMENT ORDER =====
    @PostMapping("/create")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createPayment(
            @RequestBody Map<String, Object> body,
            Authentication auth) {

        Long orderId = Long.valueOf(body.get("orderId").toString());
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getBuyer().getUser().getEmail().equals(auth.getName())) {
            throw new RuntimeException("Unauthorized");
        }

        if (order.getPaymentStatus() == Order.PaymentStatus.PAID) {
            throw new RuntimeException("Order is already paid");
        }

        // Generate Razorpay order ID
        String razorpayOrderId = "order_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);

        // Save initiated payment record
        Payment payment = Payment.builder()
                .order(order)
                .razorpayOrderId(razorpayOrderId)
                .amount(order.getTotalAmount())
                .currency("INR")
                .event(Payment.PaymentEvent.INITIATED)
                .build();
        paymentRepository.save(payment);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("razorpayOrderId", razorpayOrderId);
        response.put("amount", (long)(order.getTotalAmount() * 100)); // paise
        response.put("currency", "INR");
        response.put("keyId", razorpayKeyId);
        response.put("orderId", orderId);
        response.put("orderNumber", order.getOrderNumber());
        response.put("buyerName", order.getBuyer().getUser().getFullName());
        response.put("buyerEmail", order.getBuyer().getUser().getEmail());
        response.put("buyerPhone", order.getBuyer().getUser().getPhone() != null
                ? order.getBuyer().getUser().getPhone() : "");
        response.put("description", "AgriLink Order #" + order.getOrderNumber());

        return ResponseEntity.ok(ApiResponse.success("Payment session created", response));
    }

    // ===== VERIFY PAYMENT (Razorpay webhook / callback) =====
    @PostMapping("/verify")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> verifyPayment(
            @RequestBody Map<String, String> body,
            Authentication auth) {

        String razorpayPaymentId = body.get("razorpayPaymentId");
        String razorpayOrderId   = body.get("razorpayOrderId");
        String razorpaySignature = body.get("razorpaySignature");
        Long orderId = Long.valueOf(body.get("orderId"));

        // Prevent duplicate processing
        if (paymentRepository.existsByRazorpayPaymentId(razorpayPaymentId)) {
            return ResponseEntity.ok(ApiResponse.success("Payment already processed",
                    Map.of("status", "ALREADY_PAID")));
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Verify Razorpay signature
        boolean signatureValid = verifySignature(razorpayOrderId, razorpayPaymentId, razorpaySignature);
        if (!signatureValid) {
            // Save failed payment
            paymentRepository.save(Payment.builder()
                    .order(order)
                    .razorpayOrderId(razorpayOrderId)
                    .razorpayPaymentId(razorpayPaymentId)
                    .amount(order.getTotalAmount())
                    .currency("INR")
                    .event(Payment.PaymentEvent.FAILED)
                    .failureReason("Signature verification failed")
                    .build());
            throw new RuntimeException("Payment verification failed. Invalid signature.");
        }

        // Mark order as PAID
        order.setPaymentStatus(Order.PaymentStatus.PAID);
        order.setPaymentId(razorpayPaymentId);
        orderRepository.save(order);

        // Update buyer's total spent
        Buyer buyer = order.getBuyer();
        buyer.setTotalSpent(buyer.getTotalSpent() + order.getTotalAmount());
        buyerRepository.save(buyer);

        // Save successful payment record
        paymentRepository.save(Payment.builder()
                .order(order)
                .razorpayOrderId(razorpayOrderId)
                .razorpayPaymentId(razorpayPaymentId)
                .razorpaySignature(razorpaySignature)
                .amount(order.getTotalAmount())
                .currency("INR")
                .event(Payment.PaymentEvent.SUCCEEDED)
                .build());

        // Generate PDF invoice async
        invoiceService.generateInvoice(order);

        // Send payment success email only for online payments (Razorpay/UPI/Card).
        // For COD (paymentId starts with "COD_") the email is sent after delivery OTP
        // is verified in OrderService.verifyDeliveryOtp() — not here.
        boolean isCod = razorpayPaymentId != null && razorpayPaymentId.startsWith("COD_");
        if (!isCod) {
            emailService.sendPaymentSuccess(
                    order.getBuyer().getUser().getEmail(),
                    order.getBuyer().getUser().getFullName(),
                    order.getOrderNumber(),
                    order.getTotalAmount()
            );
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "SUCCESS");
        result.put("paymentId", razorpayPaymentId);
        result.put("orderNumber", order.getOrderNumber());
        result.put("amount", order.getTotalAmount());

        return ResponseEntity.ok(ApiResponse.success("Payment successful!", result));
    }

    // ===== PAYMENT FAILURE =====
    @PostMapping("/failure")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Void>> paymentFailure(
            @RequestBody Map<String, String> body) {

        Long orderId = Long.valueOf(body.get("orderId"));
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setPaymentStatus(Order.PaymentStatus.FAILED);
        orderRepository.save(order);

        paymentRepository.save(Payment.builder()
                .order(order)
                .razorpayOrderId(body.getOrDefault("razorpayOrderId", ""))
                .amount(order.getTotalAmount())
                .currency("INR")
                .event(Payment.PaymentEvent.FAILED)
                .failureReason(body.getOrDefault("reason", "Payment failed"))
                .build());

        return ResponseEntity.ok(ApiResponse.success("Payment failure recorded"));
    }

    // ===== GET PAYMENT HISTORY =====
    @GetMapping("/history/{orderId}")
    @PreAuthorize("hasRole('BUYER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<Payment>>> getPaymentHistory(
            @PathVariable Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return ResponseEntity.ok(ApiResponse.success("Payment history",
                paymentRepository.findByOrder(order)));
    }

    // ===== GET INVOICE =====
    @GetMapping("/invoice/{orderId}")
    @PreAuthorize("hasRole('BUYER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Invoice>> getInvoice(@PathVariable Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        Invoice invoice = invoiceRepository.findByOrder(order)
                .orElseThrow(() -> new RuntimeException("Invoice not generated yet"));
        return ResponseEntity.ok(ApiResponse.success("Invoice fetched", invoice));
    }

    // ===== SIGNATURE VERIFICATION =====
    private boolean verifySignature(String razorpayOrderId, String razorpayPaymentId, String signature) {
        // Allow COD and demo payments
        if (razorpayPaymentId != null && (razorpayPaymentId.startsWith("COD_") || razorpayPaymentId.startsWith("pay_DEMO_"))) {
            log.info("COD/Demo payment — skipping signature verification for: {}", razorpayPaymentId);
            return true;
        }
        // Allow explicit skip marker
        if ("COD_SKIP_VERIFY".equals(signature)) return true;

        try {
            if (signature == null || signature.isBlank()) return false;
            String payload = razorpayOrderId + "|" + razorpayPaymentId;
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(razorpayKeySecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) hexString.append(String.format("%02x", b));
            return hexString.toString().equals(signature);
        } catch (Exception e) {
            log.error("Signature verification error: {}", e.getMessage());
            if (razorpayKeySecret.startsWith("your_")) {
                log.warn("DEV MODE: Skipping signature verification (placeholder key)");
                return true;
            }
            return false;
        }
    }
}
