package com.cryptolearn.controller;

import com.cryptolearn.entity.Transaction;
import com.cryptolearn.service.TransactionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService) {

        this.transactionService = transactionService;
    }

    @GetMapping("/{userId}")
    public List<Transaction> getUserTransactions(
            @PathVariable Long userId) {

        return transactionService.getUserTransactions(userId);
    }
}