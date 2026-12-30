package com.payflow.dto;
import com.payflow.entity.AccountStatus;
import java.math.BigDecimal;

public class AccountResponseDTO {

    private final Long id;
    private final String accountNumber;
    private final String accountHolder;
    private final BigDecimal balance;
    private final AccountStatus status;

    //constructor

    public AccountResponseDTO(Long id, String accountNumber, String accountHolder, BigDecimal balance, AccountStatus status){
        this.id= id;
        this.accountNumber=accountNumber;
        this.accountHolder=accountHolder;
        this.balance=balance;
        this.status=status;
    }
    //Getters
    public Long getId(){return  id;}
    public String getAccountNumber(){
        return  accountNumber;
    }
    public String getAccountHolder(){
        return accountHolder;
    }
    public BigDecimal getBalance(){
        return balance;
    }
    public AccountStatus getStatus(){
        return status;
    }

}
