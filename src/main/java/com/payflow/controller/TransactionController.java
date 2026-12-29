package com.payflow.controller;
import com.payflow.dto.*;
import com.payflow.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {


    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponseDTO> deposit(@Valid @RequestBody DepositRequestDTO request){
        TransactionResponseDTO response= transactionService.deposit(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponseDTO> withdraw(@Valid @RequestBody WithdrawRequestDTO request){
        TransactionResponseDTO response= transactionService.withdraw(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDTO> transactionById(@PathVariable UUID transactionId){
        TransactionResponseDTO response= transactionService.transactionById(transactionId);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<TransactionResponseDTO>> transactionByAccount(@PathVariable Long accountId){
        List<TransactionResponseDTO> response= transactionService.transactionByAccount(accountId);
        return ResponseEntity.ok(response);
    }


}
