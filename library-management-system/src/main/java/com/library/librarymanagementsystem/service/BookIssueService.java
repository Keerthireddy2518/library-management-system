package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.BookIssue;
import com.library.librarymanagementsystem.repository.BookIssueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookIssueService {

    private static final String ISSUED = "ISSUED";
    private static final String RETURNED = "RETURNED";

    private final BookIssueRepository bookIssueRepository;
    private final BookService bookService;

    public BookIssueService(BookIssueRepository bookIssueRepository,
                            BookService bookService) {
        this.bookIssueRepository = bookIssueRepository;
        this.bookService = bookService;
    }

    // ISSUE BOOK
    public BookIssue issueBook(Long bookId, Long memberId) {

        boolean alreadyIssued =
                bookIssueRepository
                        .findByBookIdAndMemberIdAndStatus(bookId, memberId, ISSUED)
                        .isPresent();

        if (alreadyIssued) {
            throw new RuntimeException("Book already issued to this member");
        }

        bookService.reduceQuantity(bookId);

        BookIssue issue = new BookIssue();
        issue.setBookId(bookId);
        issue.setMemberId(memberId);
        issue.setIssueDate(LocalDate.now());
        issue.setStatus(ISSUED);

        // NOTE: if you added dueDate in entity, keep it; otherwise remove this line
        issue.setDueDate(LocalDate.now().plusDays(7));

        return bookIssueRepository.save(issue);
    }

    // RETURN BOOK
    public BookIssue returnBook(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        if (RETURNED.equals(issue.getStatus())) {
            throw new RuntimeException("Book already returned");
        }

        issue.setReturnDate(LocalDate.now());
        issue.setStatus(RETURNED);

        bookService.increaseQuantity(issue.getBookId());

        return bookIssueRepository.save(issue);
    }

    // GET ALL
    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    // GET BY STATUS
    public List<BookIssue> getByStatus(String status) {
        return bookIssueRepository.findByStatus(status);
    }

    // OVERDUE CHECK
    public boolean isOverdue(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        return issue.getReturnDate() == null &&
                issue.getDueDate() != null &&
                LocalDate.now().isAfter(issue.getDueDate());
    }

    // FINE CALCULATION (₹10/day)
    public long calculateFine(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        LocalDate endDate =
                (issue.getReturnDate() != null)
                        ? issue.getReturnDate()
                        : LocalDate.now();

        if (issue.getDueDate() == null || !endDate.isAfter(issue.getDueDate())) {
            return 0;
        }

        return ChronoUnit.DAYS.between(issue.getDueDate(), endDate) * 10;
    }
}