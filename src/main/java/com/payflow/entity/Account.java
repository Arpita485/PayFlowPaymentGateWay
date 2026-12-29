package com.payflow.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="accounts")
public class Account {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="account_number", nullable = false, unique = true)
    private  String accountNumber;

    @Column(name="account_holder")
    private  String accountHolder;

    @Column(name="balance", precision = 15, scale = 2, nullable = false)
    private BigDecimal balance;

    @Column(name="status")
    @Enumerated(EnumType.STRING)
    private AccountStatus status;

    public Account(String accountNumber, String accountHolder, BigDecimal balance){
       this.accountNumber=accountNumber;
        this.accountHolder=accountHolder;
        this.balance=balance;
        status=AccountStatus.ACTIVE;
    }
    protected Account(){}

    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public BigDecimal getBalance() {return balance; }
    public AccountStatus getStatus(){
        return  status;
    }
    public Long getId() {return id;}

    public void updateAccountHolder(String accountHolder){
        this.accountHolder=accountHolder;
    }

    public void blockAccount(){
        if(this.status!=AccountStatus.ACTIVE){
            throw new RuntimeException("Only active accounts can be blocked");
        }
        status=AccountStatus.BLOCKED;
    }

    public void closeAccount(){
     if(this.status!=AccountStatus.ACTIVE) {
            throw new IllegalStateException("Only active account can be closed");
        }
     else if(getBalance().compareTo(BigDecimal.ZERO)!=0){
         throw new IllegalStateException("Balance must be 0 for closing the account");
     }
     this.status=AccountStatus.CLOSED;

    }

    //deposit
    public BigDecimal deposit(BigDecimal amount){
        if(amount==null){
            throw new IllegalArgumentException("Amount is null");
        }
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount is invalid or zero");
        }
        if(status!=AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account status is not Active");
        }
        balance=amount.add(balance);
        return balance;
    }

    //withdraw
    public BigDecimal withdraw(BigDecimal amount){
        if(amount==null){
            throw new IllegalArgumentException("Amount is null");
        }
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount is invalid or zero");
        }
        if(status!=AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account status is not Active");
        }
         if(balance.compareTo(amount)<0){
            throw new IllegalArgumentException("Balance is insufficient");
        }
        balance = balance.subtract(amount);
        return balance;
    }
}



