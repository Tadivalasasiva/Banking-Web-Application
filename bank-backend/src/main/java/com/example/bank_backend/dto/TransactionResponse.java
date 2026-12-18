package com.example.bank_backend.dto;

import java.time.LocalDateTime;

public class TransactionResponse {
    private Long id;
    private String transactionReference;
    private Double amount;
    private String type;
    private String fromAccountNumber;
    private String toAccountNumber;
    private String description;
    private LocalDateTime timestamp;

    public TransactionResponse() {}

    public TransactionResponse(Long id, String transactionReference, Double amount, String type,
                               String fromAccountNumber, String toAccountNumber, String description,
                               LocalDateTime timestamp) {
        this.id = id;
        this.transactionReference = transactionReference;
        this.amount = amount;
        this.type = type;
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.description = description;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getFromAccountNumber() { return fromAccountNumber; }
    public void setFromAccountNumber(String fromAccountNumber) { this.fromAccountNumber = fromAccountNumber; }

    public String getToAccountNumber() { return toAccountNumber; }
    public void setToAccountNumber(String toAccountNumber) { this.toAccountNumber = toAccountNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}