package com.LibraryManagementSystem.repository;

import com.LibraryManagementSystem.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByTitleContaining(String keyword);
}