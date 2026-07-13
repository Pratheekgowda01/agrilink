package com.agrilink.service;

import com.agrilink.dto.AuthRequest;
import com.agrilink.dto.AuthResponse;
import com.agrilink.dto.RegisterRequest;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import com.agrilink.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final FarmerRepository farmerRepository;
    private final BuyerRepository buyerRepository;
    private final OtpVerificationRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final EmailService emailService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(request.getRole())
                .status(User.AccountStatus.ACTIVE)
                .build();

        user = userRepository.save(user);

        // Create role-specific profile
        if (request.getRole() == User.Role.FARMER) {
            Farmer farmer = Farmer.builder()
                    .user(user)
                    .farmName(request.getFullName() + "'s Farm")
                    .location("Not specified")
                    .approvalStatus(Farmer.ApprovalStatus.PENDING)
                    .build();
            farmerRepository.save(farmer);
        } else if (request.getRole() == User.Role.BUYER) {
            Buyer buyer = Buyer.builder()
                    .user(user)
                    .build();
            buyerRepository.save(buyer);
        }

        // Send welcome email async
        emailService.sendRegistrationEmail(user.getEmail(), user.getFullName());

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtUtil.generateToken(userDetails, user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole().name())
                .userId(user.getId())
                .message("Registration successful")
                .build();
    }

    @Transactional
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        // Check account lock
        if (user.getLockedUntil() != null && user.getLockedUntil().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("Account is temporarily locked. Try again later.");
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (BadCredentialsException e) {
            handleFailedLogin(user);
            throw new BadCredentialsException("Invalid email or password");
        }

        // Reset failed attempts on success
        user.setFailedLoginAttempts(0);
        user.setLockedUntil(null);
        userRepository.save(user);

        if (user.getStatus() == User.AccountStatus.SUSPENDED) {
            throw new RuntimeException("Account is suspended. Contact support.");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtUtil.generateToken(userDetails, user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole().name())
                .userId(user.getId())
                .message("Login successful")
                .build();
    }

    @Transactional
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No account found with this email"));

        // Invalidate existing OTPs
        otpRepository.invalidateAllOtpsForUser(email, OtpVerification.OtpType.PASSWORD_RESET);

        String otp = generateOtp();
        OtpVerification otpVerification = OtpVerification.builder()
                .userEmail(email)
                .otp(otp)
                .type(OtpVerification.OtpType.PASSWORD_RESET)
                .expiresAt(LocalDateTime.now().plusMinutes(10))
                .build();
        otpRepository.save(otpVerification);

        emailService.sendPasswordResetOtp(email, user.getFullName(), otp);
    }

    @Transactional
    public void resetPassword(String email, String otp, String newPassword) {
        OtpVerification otpVerification = otpRepository
                .findByUserEmailAndTypeAndIsUsedFalse(email, OtpVerification.OtpType.PASSWORD_RESET)
                .orElseThrow(() -> new RuntimeException("Invalid or expired OTP"));

        if (otpVerification.isExpired()) {
            throw new RuntimeException("OTP has expired. Please request a new one.");
        }

        if (!otpVerification.getOtp().equals(otp)) {
            throw new RuntimeException("Incorrect OTP");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        otpVerification.setIsUsed(true);
        otpRepository.save(otpVerification);
    }

    private void handleFailedLogin(User user) {
        int attempts = user.getFailedLoginAttempts() + 1;
        user.setFailedLoginAttempts(attempts);

        if (attempts >= 10) {
            user.setLockedUntil(LocalDateTime.now().plusMinutes(15));
            log.warn("Account locked for user: {} after {} failed attempts", user.getEmail(), attempts);
        }
        userRepository.save(user);
    }

    private String generateOtp() {
        return String.format("%06d", new SecureRandom().nextInt(1000000));
    }
}
