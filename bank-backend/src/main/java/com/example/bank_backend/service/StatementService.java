package com.example.bank_backend.service;

import com.example.bank_backend.entity.Account;
import com.example.bank_backend.entity.Transaction;
import com.example.bank_backend.repository.AccountRepository;
import com.example.bank_backend.repository.TransactionRepository;
import com.example.bank_backend.util.PdfStatementGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class StatementService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final PdfStatementGenerator pdfGenerator;

    public StatementService(AccountRepository accountRepository,
                            TransactionRepository transactionRepository,
                            PdfStatementGenerator pdfGenerator) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.pdfGenerator = pdfGenerator;
    }

    public byte[] generatePdfStatement(Long userId, String accountNumber, LocalDate startDate, LocalDate endDate) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        if (!account.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized statement request.");
        }

        LocalDateTime start = startDate != null ? startDate.atStartOfDay() : LocalDateTime.now().minusMonths(1);
        LocalDateTime end = endDate != null ? endDate.atTime(LocalTime.MAX) : LocalDateTime.now();

        List<Transaction> transactions = transactionRepository.findByAccountAndDateRange(account, start, end);
        return pdfGenerator.buildPdf(account, transactions, start, end);
    }
}