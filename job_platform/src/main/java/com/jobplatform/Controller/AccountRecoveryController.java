package com.jobplatform.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.Service.AccountRecoveryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountRecoveryController {

    private final AccountRecoveryService accountRecoveryService;

    // Recover account: send token via email
    @PostMapping("/recover")
    public ResponseEntity<String> recoverAccount(@RequestParam String email) {
        return ResponseEntity.ok(accountRecoveryService.recoverAccount(email));
    }

    // Reset password using token
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestParam String token,
            @RequestParam String newPassword) {
        return ResponseEntity.ok(accountRecoveryService.resetPassword(token, newPassword));
    }
}
