package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final OrderRepository orderRepository;
    private final FarmerRepository farmerRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @GetMapping("/farmer")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getFarmerAnalytics(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Farmer farmer = farmerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Farmer not found"));

        Map<String, Object> analytics = new HashMap<>();

        List<Map<String, Object>> monthlyRevenue = new ArrayList<>();
        for (int i = 11; i >= 0; i--) {
            YearMonth ym = YearMonth.now().minusMonths(i);
            LocalDateTime start = ym.atDay(1).atStartOfDay();
            LocalDateTime end = ym.atEndOfMonth().atTime(23, 59, 59);

            Double revenue = orderRepository.sumRevenueByFarmerAndDateRange(farmer, start, end);
            Long orders = orderRepository.countOrdersByFarmerAndDateRange(farmer, start, end);

            Map<String, Object> month = new HashMap<>();
            month.put("month", ym.getMonth().name().substring(0, 3) + " " + ym.getYear());
            month.put("revenue", revenue != null ? revenue : 0.0);
            month.put("orders", orders != null ? orders : 0L);
            monthlyRevenue.add(month);
        }

        analytics.put("monthlyRevenue", monthlyRevenue);
        analytics.put("totalEarnings", farmer.getTotalEarnings());
        analytics.put("totalOrders", farmer.getTotalOrders());
        analytics.put("totalProducts", productRepository.countByFarmerAndStatus(farmer, Product.ProductStatus.ACTIVE));

        List<Product> products = productRepository.findByFarmerAndStatus(farmer, Product.ProductStatus.ACTIVE);
        List<Map<String, Object>> productStats = new ArrayList<>();
        for (Product p : products) {
            Map<String, Object> stat = new HashMap<>();
            stat.put("name", p.getName());
            stat.put("sold", p.getTotalSold());
            stat.put("rating", p.getAverageRating());
            productStats.add(stat);
        }
        analytics.put("productStats", productStats);

        return ResponseEntity.ok(ApiResponse.success("Analytics fetched", analytics));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAdminAnalytics() {
        Map<String, Object> analytics = new HashMap<>();

        List<Map<String, Object>> monthlyRevenue = new ArrayList<>();
        for (int i = 23; i >= 0; i--) {
            YearMonth ym = YearMonth.now().minusMonths(i);
            LocalDateTime start = ym.atDay(1).atStartOfDay();
            LocalDateTime end = ym.atEndOfMonth().atTime(23, 59, 59);
            Double revenue = orderRepository.sumTotalRevenueBetween(start, end);

            Map<String, Object> month = new HashMap<>();
            month.put("month", ym.getMonth().name().substring(0, 3) + " " + ym.getYear());
            month.put("revenue", revenue != null ? revenue : 0.0);
            monthlyRevenue.add(month);
        }

        analytics.put("monthlyRevenue", monthlyRevenue);
        analytics.put("totalUsers", userRepository.count());
        analytics.put("totalFarmers", userRepository.countByRole(User.Role.FARMER));
        analytics.put("totalBuyers", userRepository.countByRole(User.Role.BUYER));
        analytics.put("totalOrders", orderRepository.count());
        analytics.put("pendingOrders", orderRepository.countByStatus(Order.OrderStatus.PENDING));
        analytics.put("deliveredOrders", orderRepository.countByStatus(Order.OrderStatus.DELIVERED));
        analytics.put("pendingFarmerApprovals", farmerRepository.countByApprovalStatus(Farmer.ApprovalStatus.PENDING));

        return ResponseEntity.ok(ApiResponse.success("Admin analytics fetched", analytics));
    }
}
