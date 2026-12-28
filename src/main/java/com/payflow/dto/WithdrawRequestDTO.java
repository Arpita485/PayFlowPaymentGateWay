package com.payflow.dto;

import java.math.BigDecimal;

public class WithdrawRequestDTO {


    private Long accountId;

    public WithdrawRequestDTO(Long accountId, BigDecimal amount) {
        this.accountId = accountId;
        this.amount = amount;
    }

    private BigDecimal amount;



    public Long getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }


    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }


    public WithdrawRequestDTO(){};


}
