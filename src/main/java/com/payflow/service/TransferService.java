package com.payflow.service;

import com.payflow.dto.TransferRequestDTO;
import com.payflow.dto.TransferResponseDTO;
import com.payflow.entity.*;
import com.payflow.exception.ResourceNotFoundException;
import com.payflow.repository.AccountRepository;
import com.payflow.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransferService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public TransferResponseDTO transferAPI(TransferRequestDTO request) {

        if (request.getSenderAccountId().equals(request.getReceiverAccountId())) {
            throw new IllegalArgumentException("Sender and receiver accounts cannot be the same");
        }
        Long firstId = Math.min(request.getSenderAccountId(), request.getReceiverAccountId());
        Long secondId = Math.max(request.getSenderAccountId(), request.getReceiverAccountId());

        Account account1 = accountRepository.findByIdForUpdate(firstId)
                .orElseThrow(() -> new ResourceNotFoundException("Account id not found with id " + firstId));
        Account account2 = accountRepository.findByIdForUpdate(secondId)
                .orElseThrow(() -> new ResourceNotFoundException("Account id not found with id " + secondId));

        Account sender;
        Account receiver;

        if (firstId.equals(request.getSenderAccountId())) {
            sender = account1;
            receiver = account2;
        } else {
            receiver = account1;
            sender = account2;
        }
        if (sender.getStatus() != AccountStatus.ACTIVE || receiver.getStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Account is not active");
        }

        if (request.getAmount() == null) {

            throw new IllegalArgumentException("Transfer amount is null");
        }
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(("Transfer amount must be greater than zero"));
        }

        if (sender.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Transfer amount  is insufficient");
        }

        sender.withdraw(request.getAmount());
        receiver.deposit(request.getAmount());

        // Generate one common ID for this transfer
        UUID transferId = UUID.randomUUID();
        Instant createdAt= Instant.now();


        Transaction senderTransaction= new Transaction(
                sender,
                request.getAmount(),
                TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                createdAt,
                transferId
        );
        Transaction receiverTransaction= new Transaction(
                receiver,
                request.getAmount(),
                TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS,
                createdAt,
                transferId
        );

        transactionRepository.saveAll(List.of(senderTransaction,receiverTransaction));
        TransferResponseDTO response = new TransferResponseDTO(
                transferId,
                sender.getId(),
                sender.getAccountNumber(),
                receiver.getId(),
                receiver.getAccountNumber(),
                request.getAmount(),
                TransactionStatus.SUCCESS,
                sender.getBalance(),
                receiver.getBalance(),
                createdAt
        );

        return response;
    }

}
