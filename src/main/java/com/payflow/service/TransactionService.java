package com.payflow.service;

import com.payflow.dto.DepositRequestDTO;
import com.payflow.dto.TransactionResponseDTO;
import com.payflow.dto.WithdrawRequestDTO;
import com.payflow.entity.Account;
import com.payflow.entity.Transaction;
import com.payflow.entity.TransactionStatus;
import com.payflow.entity.TransactionType;
import com.payflow.exception.ResourceNotFoundException;
import com.payflow.repository.AccountRepository;
import com.payflow.repository.TransactionRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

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
                .orElseThrow(() -> new ResourceNotFoundException(" Account not found with id " + request.getAccountId()));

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
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with account number " + request.getAccountId()));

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

    //Transaction By Id
    public  TransactionResponseDTO transactionById(UUID transactionId){

        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with ID " + transactionId));

        Account account = transaction.getAccount();

        return new TransactionResponseDTO(
                transaction.getTransactionId(),
                account.getId(),
                account.getAccountNumber(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getCreatedAt(),
                account.getBalance()
        );
    }

    //Transaction by account
    public List<TransactionResponseDTO> transactionByAccount(Long accountId){
        List<Transaction> transaction= transactionRepository.findByAccount_IdOrderByCreatedAtDesc(accountId);

        List<TransactionResponseDTO> response= transaction.stream()
                .map(txn -> {
                    Account account = txn.getAccount();

                    return new TransactionResponseDTO(
                            txn.getTransactionId(),
                            account.getId(),
                            account.getAccountNumber(),
                            txn.getAmount(),
                            txn.getType(),
                            txn.getStatus(),
                            txn.getCreatedAt(),
                            account.getBalance()
                    );
                })
                .toList();

        return response;

    }



}
