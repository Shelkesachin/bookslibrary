package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.entity.BookTransaction;
import com.example.demo.entity.User;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // ISSUE BOOK
    public String issueBook(Long userId, Long bookId, int days) {

        // FIND USER
        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return "User not found";
        }

        // CHECK MEMBERSHIP
        if (!user.isMembershipActive().equalsIgnoreCase("ACTIVE")) {
            return "Membership expired. Cannot issue book";
        }

        // FIND BOOK
        Book book = bookRepository.findById(bookId).orElse(null);

        if (book == null) {
            return "Book not found";
        }

        // CHECK BOOK STATUS
        if (book.getStatus().equalsIgnoreCase("TAKEN")) {
            return "Book already taken";
        }

        // UPDATE BOOK STATUS
        book.setStatus("TAKEN");
        bookRepository.save(book);

        // SAVE TRANSACTION
        BookTransaction transaction = new BookTransaction();

        transaction.setUser(user);
        transaction.setBook(book);
        transaction.setIssueDate(LocalDate.now());
        transaction.setDays(days);
        transaction.setReturned("TAKEN");

        transactionRepository.save(transaction);

        return "Book Issued Successfully";
    }

    // RETURN BOOK
    public String returnBook(Long bookId) {

        BookTransaction transaction =
                transactionRepository.findByBookIdAndReturned(bookId, "TAKEN");

        if (transaction == null) {
            return "Transaction not found";
        }

        // UPDATE TRANSACTION
        transaction.setReturned("RETURNED");
        transaction.setReturnDate(LocalDate.now());

        transactionRepository.save(transaction);

        // UPDATE BOOK STATUS
        Book book = transaction.getBook();

        book.setStatus("AVAILABLE");

        bookRepository.save(book);

        return "Book Returned Successfully";
    }

    // USER HISTORY
    public List<BookTransaction> getUserTransactions(Long userId) {

        return transactionRepository.findByUserId(userId);
    }

    // CATEGORY REPORT
    public Map<String, Double> getCategoryReport() {

        List<Object[]> results =
                transactionRepository.getCategoryStats();

        Map<String, Double> report = new HashMap<>();

        long total = 0;

        // TOTAL COUNT
        for (Object[] row : results) {

            total += (Long) row[1];
        }

        // CALCULATE PERCENTAGE
        for (Object[] row : results) {

            String category = (String) row[0];

            Long count = (Long) row[1];

            double percentage =
                    ((double) count / total) * 100;

            report.put(category, percentage);
        }

        return report;
    }
}