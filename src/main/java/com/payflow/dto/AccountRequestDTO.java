package com.payflow.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class AccountRequestDTO {

    @NotBlank
    private String accountNumber;

    @NotBlank
    private String accountHolder;

    @NotNull
    @DecimalMin(value= "0.00")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal balance;

    //either we can crate getter and setter or we can use annotation like @DATA/ @Getter/ @Setter

    //Getter
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getAccountHolder( ){
        return accountHolder;
    }
    public BigDecimal getBalance( ){
        return balance;
    }

    //Setter
    public void setAccountNumber(String accountNumber){
        this.accountNumber=accountNumber;
    }
    public void setAccountHolder(String accountHolder){
        this.accountHolder=accountHolder;
    }
    public void setBalance(BigDecimal balance){
        this.balance=balance;
    }

}
