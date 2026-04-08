package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book issueBook(int id) {
        Book book = repo.findById(id).orElse(null);
        if (book != null) {
            book.setStatus("issued");
            return repo.save(book);
        }
        return null;
    }

    public Book returnBook(int id) {
        Book book = repo.findById(id).orElse(null);
        if (book != null) {
            book.setStatus("available");
            return repo.save(book);
        }
        return null;
    }

    public List<Book> searchBooks(String keyword) {
        return repo.findByTitleContaining(keyword);
    }
}