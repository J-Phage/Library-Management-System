package com.library.lms.service;

import com.library.lms.model.Book;
import com.library.lms.model.Loan;
import com.library.lms.model.Member;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.LoanRepository;
import com.library.lms.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private MemberRepository memberRepo;

    @Autowired
    private LoanRepository loanRepo;

    // --- Core Logic for Issuing a Book ---
    @Transactional
    public Loan issueBook(Integer bookId, Integer memberId, int daysToBorrow) {
        // 1. Find the book and member, or throw an error if not found
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + bookId));
        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));

        // 2. Check if a copy is available
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for this book.");
        }

        // 3. Decrease the available copies by 1
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);

        // 4. Create the Loan record
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setIssueDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(daysToBorrow)); // e.g., 14 days
        loan.setStatus("Issued");
        loan.setFineAmount(0.0);

        return loanRepo.save(loan);
    }
}