package com.maatrshri.backend.controller;

import com.maatrshri.backend.entity.Admin;
import com.maatrshri.backend.repository.AdminRepository;
import com.maatrshri.backend.security.JwtUtil;
import com.maatrshri.backend.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminRepository adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Value("${spring.profiles.active:local}")
    private String activeProfile;

    public AdminController(AdminRepository adminRepo, PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil, EmailService emailService) {
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.emailService = emailService;
    }

    // POST /api/admin/setup — Create the first admin
    @PostMapping("/setup")
    public ResponseEntity<?> setup(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        if (adminRepo.existsByEmail(email)) {
            return ResponseEntity.badRequest().body(Map.of("error", "Admin already exists"));
        }

        Admin admin = Admin.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .build();
        adminRepo.save(admin);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Admin created successfully"));
    }

    // POST /api/admin/login — JWT login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        Optional<Admin> adminOpt = adminRepo.findByEmail(email);
        if (adminOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid credentials"));
        }

        Admin admin = adminOpt.get();
        if (!passwordEncoder.matches(password, admin.getPassword())) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid credentials"));
        }

        String token = jwtUtil.generateToken(admin.getId());
        return ResponseEntity.ok(Map.of("token", token, "email", admin.getEmail()));
    }

    // POST /api/admin/forgot-password — Generate reset code + email
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> body) {
        String email = body.get("email");

        Optional<Admin> adminOpt = adminRepo.findByEmail(email);
        if (adminOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No admin account found with this email"));
        }

        Admin admin = adminOpt.get();
        String resetCode = String.valueOf(100000 + SECURE_RANDOM.nextInt(900000));
        admin.setResetCode(resetCode);
        admin.setResetCodeExpires(LocalDateTime.now().plusMinutes(15));
        adminRepo.save(admin);

        // Try to send email
        try {
            emailService.sendEmail(email,
                    "Admin Password Reset Code - MAATRSHRI Group",
                    "Your password reset code is: " + resetCode + "\n\nThis code is valid for 15 minutes.");
        } catch (Exception e) {
            // Log silently — email delivery is best-effort
        }

        // Only include devCode in non-production environments
        Map<String, String> response = new HashMap<>();
        response.put("message", "Verification code generated.");
        if (!"prod".equalsIgnoreCase(activeProfile)) {
            response.put("devCode", resetCode);
        }
        return ResponseEntity.ok(response);
    }

    // POST /api/admin/reset-password — Reset password with code
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String resetCode = body.get("resetCode");
        String newPassword = body.get("newPassword");

        Optional<Admin> adminOpt = adminRepo.findByEmailAndResetCodeAndResetCodeExpiresAfter(
                email, resetCode, LocalDateTime.now());

        if (adminOpt.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Invalid or expired verification code"));
        }

        Admin admin = adminOpt.get();
        admin.setPassword(passwordEncoder.encode(newPassword));
        admin.setResetCode(null);
        admin.setResetCodeExpires(null);
        adminRepo.save(admin);

        return ResponseEntity.ok(Map.of("message", "Password reset successfully! You can now log in."));
    }

    // POST /api/admin/reply — Send custom email reply (protected)
    @PostMapping("/reply")
    public ResponseEntity<?> reply(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String subject = body.get("subject");
        String message = body.get("message");

        if (email == null || subject == null || message == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Email, subject, and message are required."));
        }

        try {
            emailService.sendEmail(email, subject, message);
            return ResponseEntity.ok(Map.of("message", "Email sent successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to send email."));
        }
    }
}
