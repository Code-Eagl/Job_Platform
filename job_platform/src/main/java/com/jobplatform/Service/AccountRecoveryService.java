package com.jobplatform.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobplatform.DTO.EmailRequest;
import com.jobplatform.Repository.UserRepository;
import com.jobplatform.Entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountRecoveryService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    // In-memory storage for reset tokens
    private final Map<String, String> tokenStorage = new HashMap<>();

    // Step 1: Generate reset token and send email
    public String recoverAccount(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();
        tokenStorage.put(token, email);

        // Send email
        EmailRequest request = EmailRequest.builder()
                .to(email)
                .subject("Password Reset Request")
                .body("Use this token to reset your password: " + token)
                .build();
        emailService.sendEmail(request);

        return "Recovery email sent to " + email;
    }

    // Step 2: Reset password using token
    public String resetPassword(String token, String newPassword) {
        if (!tokenStorage.containsKey(token)) {
            throw new RuntimeException("Invalid or expired token");
        }

        String email = tokenStorage.get(token);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // Remove token after use
        tokenStorage.remove(token);

        return "Password reset successful for " + email;
    }
}
