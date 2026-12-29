package com.payflow.dto;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class TransferRequestDTO {

    public TransferRequestDTO() {
    }

    @NotNull
    private Long senderAccountId;

    @NotNull
    private Long receiverAccountId;

    private BigDecimal amount;

    public Long getSenderAccountId() {
        return senderAccountId;
    }

    public Long getReceiverAccountId() {
        return receiverAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setSenderAccountId(Long senderAccountId) {
        this.senderAccountId = senderAccountId;
    }

    public void setReceiverAccountId(Long receiverAccountId) {
        this.receiverAccountId = receiverAccountId;
    }

    public void setAccount(BigDecimal account) {
        this.amount = amount;
    }


    public TransferRequestDTO(Long senderAccountId, Long receiverAccountId, BigDecimal account) {
        this.senderAccountId = senderAccountId;
        this.receiverAccountId = receiverAccountId;
        this.amount = account;
    }
}
