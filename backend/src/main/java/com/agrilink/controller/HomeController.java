package com.agrilink.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("app", "AgriLink - AI Agriculture Marketplace");
        info.put("status", "✅ Running");
        info.put("version", "1.0.0");
        info.put("timestamp", LocalDateTime.now().toString());
        info.put("endpoints", Map.of(
            "auth",      "/api/auth/register | /api/auth/login",
            "products",  "/api/products/all  | /api/products/filter",
            "orders",    "/api/orders/create | /api/orders/history",
            "payment",   "/api/payment/create | /api/payment/verify",
            "admin",     "/api/admin/dashboard (ADMIN role)",
            "analytics", "/api/analytics/farmer | /api/analytics/admin"
        ));
        info.put("frontend", "Open agrilink/frontend/pages/index.html in your browser");
        return ResponseEntity.ok(info);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "AgriLink Backend"));
    }
}
