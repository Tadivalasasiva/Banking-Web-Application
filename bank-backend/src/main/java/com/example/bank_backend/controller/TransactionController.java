package com.example.bank_backend.controller;

import com.example.bank_backend.dto.TransactionResponse;
import com.example.bank_backend.dto.TransferRequest;
import com.example.bank_backend.security.UserPrincipal;
import com.example.bank_backend.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transferFunds(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @Valid @RequestBody TransferRequest request) {
        return ResponseEntity.ok(transactionService.transferFunds(currentUser.getId(), request));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<Page<TransactionResponse>> getTransactionHistory(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @PathVariable String accountNumber,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(transactionService.getTransactionHistory(currentUser.getId(), accountNumber, pageable));
    }
}