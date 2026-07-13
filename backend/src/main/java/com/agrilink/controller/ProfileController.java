package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import com.agrilink.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProfileController {

    private final UserRepository userRepository;
    private final FarmerRepository farmerRepository;
    private final BuyerRepository buyerRepository;
    private final FileStorageService fileStorageService;

    // ===== GET MY PROFILE =====
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getProfile(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Map<String, Object> profile = new java.util.LinkedHashMap<>();
        profile.put("id", user.getId());
        profile.put("fullName", user.getFullName());
        profile.put("email", user.getEmail());
        profile.put("phone", user.getPhone());
        profile.put("role", user.getRole());
        profile.put("status", user.getStatus());
        profile.put("profileImageUrl", user.getProfileImageUrl());
        profile.put("createdAt", user.getCreatedAt());

        if (user.getRole() == User.Role.FARMER) {
            farmerRepository.findByUserId(user.getId()).ifPresent(f -> {
                profile.put("farmName", f.getFarmName());
                profile.put("location", f.getLocation());
                profile.put("farmDescription", f.getFarmDescription());
                profile.put("approvalStatus", f.getApprovalStatus());
                profile.put("totalEarnings", f.getTotalEarnings());
                profile.put("totalOrders", f.getTotalOrders());
                profile.put("farmerId", f.getId());
            });
        } else if (user.getRole() == User.Role.BUYER) {
            buyerRepository.findByUserId(user.getId()).ifPresent(b -> {
                profile.put("deliveryAddress", b.getDeliveryAddress());
                profile.put("city", b.getCity());
                profile.put("state", b.getState());
                profile.put("pincode", b.getPincode());
                profile.put("totalOrders", b.getTotalOrders());
                profile.put("totalSpent", b.getTotalSpent());
                profile.put("buyerId", b.getId());
            });
        }

        return ResponseEntity.ok(ApiResponse.success("Profile fetched", profile));
    }

    // ===== UPDATE USER PROFILE =====
    @PutMapping("/update")
    public ResponseEntity<ApiResponse<Void>> updateProfile(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (body.containsKey("fullName") && !body.get("fullName").isBlank())
            user.setFullName(body.get("fullName"));
        if (body.containsKey("phone"))
            user.setPhone(body.get("phone"));
        userRepository.save(user);

        // Update farmer-specific fields
        if (user.getRole() == User.Role.FARMER) {
            farmerRepository.findByUserId(user.getId()).ifPresent(f -> {
                if (body.containsKey("farmName") && !body.get("farmName").isBlank())
                    f.setFarmName(body.get("farmName"));
                if (body.containsKey("location") && !body.get("location").isBlank())
                    f.setLocation(body.get("location"));
                if (body.containsKey("farmDescription"))
                    f.setFarmDescription(body.get("farmDescription"));
                farmerRepository.save(f);
            });
        }

        // Update buyer-specific fields
        if (user.getRole() == User.Role.BUYER) {
            buyerRepository.findByUserId(user.getId()).ifPresent(b -> {
                if (body.containsKey("deliveryAddress"))
                    b.setDeliveryAddress(body.get("deliveryAddress"));
                if (body.containsKey("city"))
                    b.setCity(body.get("city"));
                if (body.containsKey("state"))
                    b.setState(body.get("state"));
                if (body.containsKey("pincode"))
                    b.setPincode(body.get("pincode"));
                buyerRepository.save(b);
            });
        }

        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully"));
    }

    // ===== UPLOAD PROFILE PHOTO =====
    @PostMapping("/photo")
    public ResponseEntity<ApiResponse<String>> uploadPhoto(
            @RequestParam("file") MultipartFile file,
            Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String url = fileStorageService.storeFile(file);
        user.setProfileImageUrl(url);
        userRepository.save(user);

        return ResponseEntity.ok(ApiResponse.success("Photo uploaded", url));
    }

    // ===== CHANGE PASSWORD =====
    @PutMapping("/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String newPassword = body.get("newPassword");
        if (newPassword == null || newPassword.length() < 6)
            throw new RuntimeException("Password must be at least 6 characters");

        org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder encoder =
                new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder(12);
        user.setPassword(encoder.encode(newPassword));
        userRepository.save(user);

        return ResponseEntity.ok(ApiResponse.success("Password changed successfully"));
    }
}
