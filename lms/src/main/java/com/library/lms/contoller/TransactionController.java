package com.library.lms.controller;

import com.library.lms.model.Loan;
import com.library.lms.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private LibraryService libraryService;

    // Endpoint to issue a book
    // Example URL: POST http://localhost:8080/api/transactions/issue?bookId=1&memberId=1
    @PostMapping("/issue")
    public Loan issueBook(
            @RequestParam Integer bookId, 
            @RequestParam Integer memberId,
            @RequestParam(defaultValue = "14") int daysToBorrow) {
        
        return libraryService.issueBook(bookId, memberId, daysToBorrow);
    }
}