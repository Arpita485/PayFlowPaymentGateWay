package com.payflow.dto;

import com.payflow.entity.TransactionStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class TransferResponseDTO {

    public TransferResponseDTO(UUID transferId, Long senderAccountId, String senderAccountNumber, Long receiverAccountId, String receiverAccountNumber, BigDecimal amount, TransactionStatus status, BigDecimal senderUpdatedBalance, BigDecimal receiverUpdatedBalance, Instant createdAt) {
        this.transferId = transferId;
        this.senderAccountId = senderAccountId;
        this.senderAccountNumber = senderAccountNumber;
        this.receiverAccountId = receiverAccountId;
        this.receiverAccountNumber = receiverAccountNumber;
        this.amount = amount;
        this.status = status;
        this.senderUpdatedBalance = senderUpdatedBalance;
        this.receiverUpdatedBalance = receiverUpdatedBalance;
        this.createdAt = createdAt;
    }

    private UUID transferId;
    private Long senderAccountId;
    private String senderAccountNumber;
    private Long receiverAccountId;
    private String receiverAccountNumber;
    private BigDecimal amount;
    private TransactionStatus status;
    private BigDecimal senderUpdatedBalance;
    private BigDecimal receiverUpdatedBalance;
    private Instant createdAt;

    public UUID getTransferId() {
        return transferId;
    }

    public Long getSenderAccountId() {
        return senderAccountId;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public Long getReceiverAccountId() {
        return receiverAccountId;
    }

    public String getReceiverAccountNumber() {
        return receiverAccountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public BigDecimal getSenderUpdatedBalance() {
        return senderUpdatedBalance;
    }

    public BigDecimal getReceiverUpdatedBalance() {
        return receiverUpdatedBalance;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setTransferId(UUID transferId) {
        this.transferId = transferId;
    }

    public void setSenderAccountId(Long senderAccountId) {
        this.senderAccountId = senderAccountId;
    }

    public void setSenderAccountNumber(String senderAccountNumber) {
        this.senderAccountNumber = senderAccountNumber;
    }

    public void setReceiverAccountId(Long receiverAccountId) {
        this.receiverAccountId = receiverAccountId;
    }

    public void setReceiverAccountNumber(String receiverAccountNumber) {
        this.receiverAccountNumber = receiverAccountNumber;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public void setSenderUpdatedBalance(BigDecimal senderUpdatedBalance) {
        this.senderUpdatedBalance = senderUpdatedBalance;
    }

    public void setReceiverUpdatedBalance(BigDecimal receiverUpdatedBalance) {
        this.receiverUpdatedBalance = receiverUpdatedBalance;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
