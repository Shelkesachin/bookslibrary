package com.example.demo.controller;

import com.example.demo.entity.BookTransaction;
import com.example.demo.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    // ISSUE BOOK
    @PostMapping("/issue")
    public String issueBook(
            @RequestParam Long userId,
            @RequestParam Long bookId,
            @RequestParam int days) {

        return service.issueBook(userId, bookId, days);
    }

    // RETURN BOOK
    @PostMapping("/return")
    public String returnBook(@RequestParam Long bookId) {

        return service.returnBook(bookId);
    }

    // USER HISTORY
    @GetMapping("/user/{userId}")
    public List<BookTransaction> getUserHistory(
            @PathVariable Long userId) {

        return service.getUserTransactions(userId);
    }
    
    @GetMapping("/report/categories")
    public Map<String, Double> getCategoryReport() {

        return service.getCategoryReport();
    }
  
   
}