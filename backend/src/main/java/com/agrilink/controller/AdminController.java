package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import com.agrilink.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserRepository userRepository;
    private final FarmerRepository farmerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final AdminEarningsRepository adminEarningsRepository;
    private final EmailService emailService;

    // ===== Dashboard Stats =====
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("totalFarmers", userRepository.countByRole(User.Role.FARMER));
        stats.put("totalBuyers", userRepository.countByRole(User.Role.BUYER));
        stats.put("totalProducts", productRepository.count());
        stats.put("activeProducts", productRepository.countByStatus(Product.ProductStatus.ACTIVE));
        stats.put("totalOrders", orderRepository.count());
        stats.put("pendingOrders", orderRepository.countByStatus(Order.OrderStatus.PENDING));
        stats.put("pendingFarmers", farmerRepository.countByApprovalStatus(Farmer.ApprovalStatus.PENDING));

        // Total confirmed revenue (only orders where delivery OTP was verified)
        Double totalEarnings = adminEarningsRepository.sumTotalEarnings();
        stats.put("totalEarnings", totalEarnings != null ? totalEarnings : 0.0);
        stats.put("deliveredOrders", orderRepository.countByStatus(Order.OrderStatus.DELIVERED));

        return ResponseEntity.ok(ApiResponse.success("Dashboard stats", stats));
    }

    // ===== Admin Earnings (confirmed on delivery) =====
    @GetMapping("/earnings")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getEarnings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<AdminEarnings> earningsPage = adminEarningsRepository.findAllByOrderByConfirmedAtDesc(pageable);

        // Monthly breakdown for last 12 months
        List<Map<String, Object>> monthly = new ArrayList<>();
        for (int i = 11; i >= 0; i--) {
            YearMonth ym = YearMonth.now().minusMonths(i);
            LocalDateTime start = ym.atDay(1).atStartOfDay();
            LocalDateTime end = ym.atEndOfMonth().atTime(23, 59, 59);
            Double rev = adminEarningsRepository.sumEarningsBetween(start, end);
            Long count = adminEarningsRepository.countDeliveriesBetween(start, end);
            Map<String, Object> m = new HashMap<>();
            m.put("month", ym.getMonth().name().substring(0, 3) + " " + ym.getYear());
            m.put("revenue", rev != null ? rev : 0.0);
            m.put("deliveries", count != null ? count : 0L);
            monthly.add(m);
        }

        Double total = adminEarningsRepository.sumTotalEarnings();

        Map<String, Object> result = new HashMap<>();
        result.put("totalEarnings", total != null ? total : 0.0);
        result.put("monthlyBreakdown", monthly);
        result.put("recentDeliveries", earningsPage);

        return ResponseEntity.ok(ApiResponse.success("Admin earnings fetched", result));
    }

    // ===== User Management =====
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<Page<User>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String query) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<User> users = query != null && !query.isBlank()
                ? userRepository.searchUsers(query, pageable)
                : userRepository.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success("Users fetched", users));
    }

    @PutMapping("/users/{id}/suspend")
    public ResponseEntity<ApiResponse<Void>> suspendUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setStatus(User.AccountStatus.SUSPENDED);
        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success("User suspended"));
    }

    @PutMapping("/users/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activateUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setStatus(User.AccountStatus.ACTIVE);
        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success("User activated"));
    }

    // ===== Farmer Management =====
    @GetMapping("/farmers/pending")
    public ResponseEntity<ApiResponse<Page<Farmer>>> getPendingFarmers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Farmer> farmers = farmerRepository.findByApprovalStatus(Farmer.ApprovalStatus.PENDING, pageable);
        return ResponseEntity.ok(ApiResponse.success("Pending farmers", farmers));
    }

    @PutMapping("/farmers/{id}/approve")
    public ResponseEntity<ApiResponse<Void>> approveFarmer(@PathVariable Long id) {
        Farmer farmer = farmerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
        farmer.setApprovalStatus(Farmer.ApprovalStatus.APPROVED);
        farmerRepository.save(farmer);
        emailService.sendFarmerApproval(farmer.getUser().getEmail(), farmer.getUser().getFullName());
        return ResponseEntity.ok(ApiResponse.success("Farmer approved"));
    }

    @PutMapping("/farmers/{id}/reject")
    public ResponseEntity<ApiResponse<Void>> rejectFarmer(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        Farmer farmer = farmerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
        farmer.setApprovalStatus(Farmer.ApprovalStatus.REJECTED);
        farmer.setRejectionReason(body.get("reason"));
        farmerRepository.save(farmer);
        emailService.sendFarmerRejection(farmer.getUser().getEmail(),
                farmer.getUser().getFullName(), body.get("reason"));
        return ResponseEntity.ok(ApiResponse.success("Farmer rejected"));
    }

    // ===== Product Management =====
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<Page<Product>>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> products = productRepository.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success("Products fetched", products));
    }

    @PutMapping("/products/{id}/suspend")
    public ResponseEntity<ApiResponse<Void>> suspendProduct(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStatus(Product.ProductStatus.SUSPENDED);
        productRepository.save(product);
        emailService.sendDeliveryStatusUpdate(
                product.getFarmer().getUser().getEmail(),
                product.getFarmer().getUser().getFullName(),
                product.getName(),
                "SUSPENDED"
        );
        return ResponseEntity.ok(ApiResponse.success("Product suspended"));
    }

    // ===== Order Management =====
    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<Page<Order>>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Order> orders = orderRepository.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success("Orders fetched", orders));
    }
}
