package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.dto.ResetPasswordRequest;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ForgetPasswordService {


    private final UserRepository userRepository;
    private final EmailService emailService;

    private final Map<String, TokenInfo> resetTokens = new HashMap<>();
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String sendResetToken(String email) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return "Email not found.";
        }

        String token = UUID.randomUUID().toString();
        LocalDateTime expiration = LocalDateTime.now().plusMinutes(30);
        resetTokens.put(email, new TokenInfo(token, expiration));

        String resetLink = "http://localhost:3000/resetPassword?token=" + token + "&email=" + email;

        String subject = "Reset your password";
        String body = "Click the link to reset your password:\n\n" + resetLink + "\n\nNote: It expires in 30 minutes.";
        emailService.sendEmail(email, subject, body);

        return "Password reset link sent.";
    }

    public String resetPassword(ResetPasswordRequest request) {
        TokenInfo tokenInfo = resetTokens.get(request.getEmail());

        if (tokenInfo == null || !tokenInfo.token.equals(request.getToken())) {
            return "Invalid or expired token.";
        }

        if (tokenInfo.expiration.isBefore(LocalDateTime.now())) {
            resetTokens.remove(request.getEmail());
            return "Token expired.";
        }

        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            return "User not found.";
        }

        User user = userOpt.get();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        resetTokens.remove(request.getEmail());

        return "Password reset successful.";
    }

    // Inner class to store token details
    private static class TokenInfo {
        String token;
        LocalDateTime expiration;

        TokenInfo(String token, LocalDateTime expiration) {
            this.token = token;
            this.expiration = expiration;
        }
    }
}
