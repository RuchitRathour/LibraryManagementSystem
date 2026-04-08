package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @PutMapping("/issue/{id}")
    public Book issueBook(@PathVariable int id) {
        return service.issueBook(id);
    }

    @PutMapping("/return/{id}")
    public Book returnBook(@PathVariable int id) {
        return service.returnBook(id);
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String keyword) {
        return service.searchBooks(keyword);
    }
}