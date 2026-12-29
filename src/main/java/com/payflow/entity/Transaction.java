package com.payflow.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @UuidGenerator
    private  UUID transactionId;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private  Account account;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(name="transfer_id")
    private UUID transferId;

    public Transaction( Account account, BigDecimal amount, TransactionType type, TransactionStatus status, Instant createdAt, UUID transferId) {
        this.account = account;
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
        this.transferId = transferId;
    }

    protected Transaction(){}

    public Transaction(  Account account, BigDecimal amount, TransactionType type, TransactionStatus status, Instant createdAt){
        this.account=account;
        this.amount=amount;
        this.type=type;
        this.status=status;
        this.createdAt=createdAt;
    }

    public UUID getTransactionId( ){return transactionId;}
    public Account getAccount( ){return account;}
    public BigDecimal getAmount( ){return amount;}
    public TransactionType getType( ){return  type;}
    public TransactionStatus getStatus( ){return status;}
    public Instant getCreatedAt( ){return  createdAt;}
    public UUID getTransferId() {return transferId;}
}
