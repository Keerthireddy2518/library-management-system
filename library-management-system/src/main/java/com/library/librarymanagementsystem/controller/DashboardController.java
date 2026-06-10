package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.DashboardDTO;
import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.MemberRepository;
import com.library.librarymanagementsystem.repository.BookIssueRepository;
import com.library.librarymanagementsystem.service.BookIssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueRepository bookIssueRepository;
    private final BookIssueService bookIssueService;

    public DashboardController(BookRepository bookRepository,
                               MemberRepository memberRepository,
                               BookIssueRepository bookIssueRepository,
                               BookIssueService bookIssueService) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueRepository = bookIssueRepository;
        this.bookIssueService = bookIssueService;
    }

    @GetMapping
    public ApiResponse<DashboardDTO> getDashboard() {

        DashboardDTO dto = new DashboardDTO();

        // Basic counts
        dto.setTotalBooks(bookRepository.count());
        dto.setTotalMembers(memberRepository.count());
        dto.setIssuedBooks(bookIssueRepository.count());

        // Overdue books calculation
        long overdueCount = bookIssueRepository.findAll()
                .stream()
                .filter(issue -> bookIssueService.isOverdue(issue.getId()))
                .count();

        dto.setOverdueBooks(overdueCount);

        // Total fine calculation
        long totalFine = bookIssueRepository.findAll()
                .stream()
                .mapToLong(issue -> bookIssueService.calculateFine(issue.getId()))
                .sum();

        dto.setTotalFine(totalFine);

        return new ApiResponse<>(
                "Dashboard data fetched successfully",
                dto,
                true
        );
    }
}