package com.example.bank_backend.controller;

import com.example.bank_backend.dto.AccountResponse;
import com.example.bank_backend.security.UserPrincipal;
import com.example.bank_backend.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/primary")
    public ResponseEntity<AccountResponse> getPrimaryAccount(@AuthenticationPrincipal UserPrincipal currentUser) {
        return ResponseEntity.ok(accountService.getAccountByUserId(currentUser.getId()));
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<Double> getBalance(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getBalance(currentUser.getId(), accountNumber));
    }
}