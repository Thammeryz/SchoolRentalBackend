package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.dto.ResetPasswordRequest;
import com.RentalBook.RentalBook.service.ForgetPasswordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class ForgotPasswordController {


    private final ForgetPasswordService forgotPasswordService;

    @GetMapping("/forgot-password/{email}")
    public ResponseEntity<String> forgotPassword(@PathVariable String email) {
        String message = forgotPasswordService.sendResetToken(email);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request) {
        String result = forgotPasswordService.resetPassword(request);
        return ResponseEntity.ok(result);
    }
}
