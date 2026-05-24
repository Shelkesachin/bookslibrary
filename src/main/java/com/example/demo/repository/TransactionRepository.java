package com.example.demo.repository;

import com.example.demo.entity.BookTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<BookTransaction, Long> {

    List<BookTransaction> findByUserId(Long userId);
    

    BookTransaction findByBookIdAndReturnedFalse(Long bookId);
    
    @Query("""
    		SELECT bt.book.category, COUNT(bt)
    		FROM BookTransaction bt
    		GROUP BY bt.book.category
    		""")
    		List<Object[]> getCategoryStats();


	BookTransaction findByBookIdAndReturned(Long bookId, String string);
    		
    		
    		  
    		   
    		
}