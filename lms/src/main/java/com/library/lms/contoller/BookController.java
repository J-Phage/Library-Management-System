package com.library.lms.controller;

import com.library.lms.model.Book;
import com.library.lms.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*") // Allows your HTML frontend to connect
public class BookController {

    @Autowired
    private BookRepository bookRepo;

    // 1. Get all books (with optional search)
    @GetMapping
    public List<Book> getAllBooks(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            return bookRepo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(search, search);
        }
        return bookRepo.findAll();
    }

    // 2. Add a new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        // If availableCopies isn't provided, set it to totalCopies automatically
        if (book.getAvailableCopies() == null) {
            book.setAvailableCopies(book.getTotalCopies());
        }
        return bookRepo.save(book);
    }
}