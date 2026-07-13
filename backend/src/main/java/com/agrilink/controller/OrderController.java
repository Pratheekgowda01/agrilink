package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.dto.OrderRequest;
import com.agrilink.entity.DeliveryTracking;
import com.agrilink.entity.Order;
import com.agrilink.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Order>> createOrder(
            @Valid @RequestBody OrderRequest request,
            Authentication auth) {
        Order order = orderService.placeOrder(request, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Order placed successfully", order));
    }

    @GetMapping("/history")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Page<Order>>> getOrderHistory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication auth) {
        Page<Order> orders = orderService.getBuyerOrders(auth.getName(), page, size);
        return ResponseEntity.ok(ApiResponse.success("Orders fetched", orders));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('BUYER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Order>> getOrderById(
            @PathVariable Long id,
            Authentication auth) {
        Order order = orderService.getOrderById(id, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Order fetched", order));
    }

    @GetMapping("/farmer-orders")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<Page<Order>>> getFarmerOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication auth) {
        Page<Order> orders = orderService.getFarmerOrders(auth.getName(), page, size);
        return ResponseEntity.ok(ApiResponse.success("Orders fetched", orders));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('FARMER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Order>> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body,
            Authentication auth) {
        Order.OrderStatus status = Order.OrderStatus.valueOf(body.get("status"));
        Order order = orderService.updateOrderStatus(id, status, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Order status updated", order));
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Order>> cancelOrder(
            @PathVariable Long id,
            @RequestBody Map<String, String> body,
            Authentication auth) {
        Order order = orderService.cancelOrder(id, body.get("reason"), auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Order cancelled", order));
    }

    @PostMapping("/{id}/verify-otp")
    public ResponseEntity<ApiResponse<Boolean>> verifyDeliveryOtp(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        boolean result = orderService.verifyDeliveryOtp(id, body.get("otp"));
        return ResponseEntity.ok(ApiResponse.success("Delivery confirmed", result));
    }

    @PostMapping("/{id}/resend-otp")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Void>> resendDeliveryOtp(
            @PathVariable Long id,
            Authentication auth) {
        orderService.resendDeliveryOtp(id, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("New OTP sent to your email"));
    }

    @GetMapping("/{id}/track")
    public ResponseEntity<ApiResponse<List<DeliveryTracking>>> trackOrder(@PathVariable Long id) {
        List<DeliveryTracking> tracking = orderService.getOrderTracking(id);
        return ResponseEntity.ok(ApiResponse.success("Tracking info fetched", tracking));
    }
}
