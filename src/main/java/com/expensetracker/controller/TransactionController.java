package com.expensetracker.controller;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import com.expensetracker.repository.TransactionRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    // ADD TRANSACTION (Income / Expense)
    @PostMapping("/{userId}")
    public Transaction addTransaction(
            @PathVariable Long userId,
            @RequestBody Transaction transaction) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        transaction.setUser(user);
        return transactionRepository.save(transaction);
    }

    // GET ALL TRANSACTIONS FOR USER
    @GetMapping("/{userId}")
    public List<Transaction> getTransactions(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return transactionRepository.findByUser(user);
    }

    // GET TRANSACTIONS BY TYPE (INCOME / EXPENSE)
    @GetMapping("/{userId}/type/{type}")
    public List<Transaction> getTransactionsByType(
            @PathVariable Long userId,
            @PathVariable String type) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return transactionRepository.findByUserAndType(user, type.toUpperCase());
    }
}
