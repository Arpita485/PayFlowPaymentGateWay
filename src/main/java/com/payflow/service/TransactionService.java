package com.payflow.service;

import com.payflow.dto.DepositRequestDTO;
import com.payflow.dto.TransactionResponseDTO;
import com.payflow.dto.WithdrawRequestDTO;
import com.payflow.entity.Account;
import com.payflow.entity.Transaction;
import com.payflow.entity.TransactionStatus;
import com.payflow.entity.TransactionType;
import com.payflow.repository.AccountRepository;
import com.payflow.repository.TransactionRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;

    }

    @Transactional
    public TransactionResponseDTO deposit(DepositRequestDTO request) {
        Account account = accountRepository.findByIdForUpdate(request.getAccountId())
                .orElseThrow(() -> new RuntimeException(" Account not found"));

        account.deposit(request.getAmount());
        Transaction transaction = new Transaction(
                account,
                request.getAmount(),
                TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS,
                Instant.now()
        );
        transaction= transactionRepository.save(transaction);
        return new TransactionResponseDTO(
                transaction.getTransactionId(),
                request.getAccountId(),
                account.getAccountNumber(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getCreatedAt(),
                account.getBalance()
        );
    }

    @Transactional
    public TransactionResponseDTO withdraw(WithdrawRequestDTO request) {

        // 1. Fetch Account entity
        Account account = accountRepository.findByIdForUpdate(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // 2. Update account balance
        account.withdraw(request.getAmount());

        // 3. Create transaction
        Transaction transaction = new Transaction(
                account,
                request.getAmount(),
                TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                Instant.now()
        );

        // 4. Save transaction
        transaction = transactionRepository.save(transaction);

        // 5. Convert entity data into Response DTO
        return new TransactionResponseDTO(
                transaction.getTransactionId(),
                request.getAccountId(),
                account.getAccountNumber(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getCreatedAt(),
                account.getBalance()
        );
    }



}
