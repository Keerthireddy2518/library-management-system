package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.BookIssueRepository;
import com.library.librarymanagementsystem.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyticsService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueRepository bookIssueRepository;

    public AnalyticsService(BookRepository bookRepository,
                            MemberRepository memberRepository,
                            BookIssueRepository bookIssueRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueRepository = bookIssueRepository;
    }

    public Map<String, Object> getAnalytics() {

        Map<String, Object> data = new HashMap<>();

        long totalBooks = bookRepository.count();
        long totalMembers = memberRepository.count();

        long totalIssued = bookIssueRepository.findByStatus("ISSUED").size();
        long totalReturned = bookIssueRepository.findByStatus("RETURNED").size();

        long overdueCount = bookIssueRepository.findAll()
                .stream()
                .filter(issue ->
                        issue.getReturnDate() == null &&
                                issue.getDueDate() != null &&
                                issue.getDueDate().isBefore(LocalDate.now())
                )
                .count();

        long totalFine = bookIssueRepository.findAll()
                .stream()
                .mapToLong(issue -> {
                    if (issue.getReturnDate() == null ||
                            issue.getDueDate() == null) return 0;

                    if (issue.getReturnDate().isAfter(issue.getDueDate())) {
                        return java.time.temporal.ChronoUnit.DAYS
                                .between(issue.getDueDate(), issue.getReturnDate()) * 10;
                    }
                    return 0;
                })
                .sum();

        data.put("totalBooks", totalBooks);
        data.put("totalMembers", totalMembers);
        data.put("issuedBooks", totalIssued);
        data.put("returnedBooks", totalReturned);
        data.put("overdueBooks", overdueCount);
        data.put("totalFine", totalFine);

        return data;
    }
}