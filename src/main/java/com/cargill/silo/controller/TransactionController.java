package com.cargill.silo.controller;

import com.cargill.silo.dto.MessageResponseDto;
import com.cargill.silo.dto.TransactionRequestDto;
import com.cargill.silo.model.Transaction;
import com.cargill.silo.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/receive")
    @PreAuthorize("hasRole('OPERATOR')")
    public ResponseEntity<Transaction> receiveGrain(@Valid @RequestBody TransactionRequestDto transactionRequest) {
        return ResponseEntity.ok(transactionService.receiveGrain(transactionRequest));
    }

    @PostMapping("/ship")
    @PreAuthorize("hasRole('OPERATOR')")
    public ResponseEntity<Transaction> shipGrain(@Valid @RequestBody TransactionRequestDto transactionRequest) {
        return ResponseEntity.ok(transactionService.shipGrain(transactionRequest));
    }
}

