package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.MemberRepository;
import com.library.librarymanagementsystem.repository.BookIssueRepository;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueRepository bookIssueRepository;
    private final BookIssueService bookIssueService;

    public DashboardService(BookRepository bookRepository,
                            MemberRepository memberRepository,
                            BookIssueRepository bookIssueRepository,
                            BookIssueService bookIssueService) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueRepository = bookIssueRepository;
        this.bookIssueService = bookIssueService;
    }

    // 📚 Total Books
    public long totalBooks() {
        return bookRepository.count();
    }

    // 👥 Total Members
    public long totalMembers() {
        return memberRepository.count();
    }

    // 📖 Issued Books
    public long issuedBooks() {
        return bookIssueRepository.findByStatus("ISSUED").size();
    }

    // 📕 Returned Books
    public long returnedBooks() {
        return bookIssueRepository.findByStatus("RETURNED").size();
    }

    // 💰 Total Fine
    public long totalFine() {
        return bookIssueRepository.findAll()
                .stream()
                .mapToLong(issue -> bookIssueService.calculateFine(issue.getId()))
                .sum();
    }
}