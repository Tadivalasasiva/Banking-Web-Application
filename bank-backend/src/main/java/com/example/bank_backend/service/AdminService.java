package com.example.bank_backend.service;

import com.example.bank_backend.dto.AccountResponse;
import com.example.bank_backend.dto.AccountStatusUpdateRequest;
import com.example.bank_backend.dto.TransactionResponse;
import com.example.bank_backend.entity.Account;
import com.example.bank_backend.entity.AccountStatus;
import com.example.bank_backend.repository.AccountRepository;
import com.example.bank_backend.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AdminService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public Page<AccountResponse> getAllAccounts(Pageable pageable) {
        return accountRepository.findAll(pageable).map(acc -> new AccountResponse(
                acc.getId(),
                acc.getAccountNumber(),
                acc.getBalance(),
                acc.getStatus().name(),
                acc.getUser().getFullName(),
                acc.getCreatedAt()
        ));
    }

    @Transactional
    public String updateAccountStatus(String accountNumber, AccountStatusUpdateRequest request) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        account.setStatus(AccountStatus.valueOf(request.getStatus().toUpperCase()));
        accountRepository.save(account);
        return "Account status updated to " + account.getStatus();
    }

    public Page<TransactionResponse> getGlobalTransactions(Pageable pageable) {
        return transactionRepository.findAll(pageable).map(t -> new TransactionResponse(
                t.getId(),
                t.getTransactionReference(),
                t.getAmount(),
                t.getType().name(),
                t.getFromAccount() != null ? t.getFromAccount().getAccountNumber() : null,
                t.getToAccount() != null ? t.getToAccount().getAccountNumber() : null,
                t.getDescription(),
                t.getTimestamp()
        ));
    }
}