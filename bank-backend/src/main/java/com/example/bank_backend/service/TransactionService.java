package com.example.bank_backend.service;

import com.example.bank_backend.dto.TransactionResponse;
import com.example.bank_backend.dto.TransferRequest;
import com.example.bank_backend.entity.Account;
import com.example.bank_backend.entity.AccountStatus;
import com.example.bank_backend.entity.Transaction;
import com.example.bank_backend.entity.TransactionType;
import com.example.bank_backend.exception.InsufficientBalanceException;
import com.example.bank_backend.repository.AccountRepository;
import com.example.bank_backend.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public TransactionResponse transferFunds(Long userId, TransferRequest request) {
        Account fromAccount = accountRepository.findByAccountNumber(request.getFromAccountNumber())
                .orElseThrow(() -> new RuntimeException("Source account not found."));

        Account toAccount = accountRepository.findByAccountNumber(request.getToAccountNumber())
                .orElseThrow(() -> new RuntimeException("Beneficiary account not found."));

        if (!fromAccount.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized transaction source.");
        }
        if (fromAccount.getStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Source account is not active.");
        }
        if (toAccount.getStatus() != AccountStatus.ACTIVE) {
            throw new RuntimeException("Beneficiary account is not active.");
        }
        if (fromAccount.getBalance() < request.getAmount()) {
            throw new InsufficientBalanceException("Insufficient funds for this transaction.");
        }

        fromAccount.setBalance(fromAccount.getBalance() - request.getAmount());
        toAccount.setBalance(toAccount.getBalance() + request.getAmount());

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                request.getAmount(),
                TransactionType.TRANSFER,
                fromAccount,
                toAccount,
                request.getDescription()
        );

        Transaction savedTx = transactionRepository.save(transaction);

        return new TransactionResponse(
                savedTx.getId(),
                savedTx.getTransactionReference(),
                savedTx.getAmount(),
                savedTx.getType().name(),
                fromAccount.getAccountNumber(),
                toAccount.getAccountNumber(),
                savedTx.getDescription(),
                savedTx.getTimestamp()
        );
    }

    public Page<TransactionResponse> getTransactionHistory(Long userId, String accountNumber, Pageable pageable) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found."));

        if (!account.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized account query.");
        }

        return transactionRepository.findAllByAccount(account, pageable).map(t -> new TransactionResponse(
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