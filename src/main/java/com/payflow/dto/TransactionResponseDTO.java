package com.payflow.dto;

import com.payflow.entity.TransactionStatus;
import com.payflow.entity.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class TransactionResponseDTO {

    private UUID transactionId;
    private Long accountId;
    private String accountNumber;
    private BigDecimal amount;
    private TransactionType type;
    private TransactionStatus status;
    private Instant createdAt;
    private BigDecimal updatedBalance;

    // Constructor
    public TransactionResponseDTO(UUID transactionId,
                                  Long accountId,
                                  String accountNumber,
                                  BigDecimal amount,
                                  TransactionType type,
                                  TransactionStatus status,
                                  Instant createdAt,
                                  BigDecimal updatedBalance) {

        this.transactionId = transactionId;
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedBalance = updatedBalance;
    }

    // Getters
    public UUID getTransactionId() {
        return transactionId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public BigDecimal getUpdatedBalance() {
        return updatedBalance;
    }
}