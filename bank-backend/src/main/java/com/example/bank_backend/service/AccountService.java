package com.example.bank_backend.service;

import com.example.bank_backend.dto.AccountResponse;
import com.example.bank_backend.entity.Account;
import com.example.bank_backend.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse getAccountByUserId(Long userId) {
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Account not found for user id: " + userId));
        return mapToResponse(account);
    }

    public Double getBalance(Long userId, String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        if (!account.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized access to account balance.");
        }
        return account.getBalance();
    }

    private AccountResponse mapToResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getStatus().name(),
                account.getUser().getFullName(),
                account.getCreatedAt()
        );
    }
}