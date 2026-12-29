package com.payflow.controller;

import com.payflow.dto.TransferRequestDTO;
import com.payflow.dto.TransferResponseDTO;
import com.payflow.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transferAPI")
    public ResponseEntity<TransferResponseDTO> transferAPI(@Valid @RequestBody TransferRequestDTO request){
        TransferResponseDTO response= transferService.transferAPI( request);
        return ResponseEntity.ok(response);
    }


}
