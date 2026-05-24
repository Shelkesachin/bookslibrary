package com.example.demo.controller;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository repository;

    @PostMapping
    public Book addBook(@RequestBody Book book) {

        book.setStatus("AVAILABLE");

        return repository.save(book);
    }

    @GetMapping
    public List<Book> getBooks() {
        return repository.findAll();
    }
    @GetMapping("/category/{category}")
    public List<Book> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    @GetMapping("/author/{author}")
    public List<Book> getByAuthor(@PathVariable String author) {
        return repository.findByAuthor(author);
    }

    @GetMapping("/status/{status}")
    public List<Book> getByStatus(@PathVariable String status) {
        return repository.findByStatus(status);
    }

    @GetMapping("/name/{name}")
    public List<Book> getByName(@PathVariable String name) {
        return repository.findByNameContaining(name);
    }
}
