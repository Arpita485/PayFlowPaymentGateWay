package com.payflow.dto;

import java.math.BigDecimal;

public class DepositRequestDTO {

    private Long accountId;
    private BigDecimal amount;

    public DepositRequestDTO(Long accountId, BigDecimal amount){
        this.accountId=accountId;
        this.amount=amount;
    }
    public DepositRequestDTO(){};

    public Long getAccountId(){return accountId;}
    public BigDecimal getAmount(){return amount;}
    public void setAccountId(Long accountId){
        this.accountId=accountId;
    }
    public void setAmount(BigDecimal amount){
        this.amount=amount;
    }
}
