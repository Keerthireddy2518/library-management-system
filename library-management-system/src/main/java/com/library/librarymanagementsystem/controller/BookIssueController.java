package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.BookIssueDTO;
import com.library.librarymanagementsystem.model.BookIssue;
import com.library.librarymanagementsystem.service.BookIssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class BookIssueController {

    private final BookIssueService bookIssueService;

    public BookIssueController(BookIssueService bookIssueService) {
        this.bookIssueService = bookIssueService;
    }

    // ISSUE BOOK
    @PostMapping("/issue")
    public ApiResponse<BookIssueDTO> issueBook(@RequestParam Long bookId,
                                               @RequestParam Long memberId) {

        BookIssue issue = bookIssueService.issueBook(bookId, memberId);

        return new ApiResponse<>(
                "Book issued successfully",
                convertToDTO(issue),
                true
        );
    }

    // RETURN BOOK
    @PutMapping("/return/{issueId}")
    public ApiResponse<BookIssueDTO> returnBook(@PathVariable Long issueId) {

        BookIssue issue = bookIssueService.returnBook(issueId);

        return new ApiResponse<>(
                "Book returned successfully",
                convertToDTO(issue),
                true
        );
    }

    // GET ALL ISSUES
    @GetMapping
    public ApiResponse<List<BookIssueDTO>> getAllIssues() {

        List<BookIssueDTO> issues = bookIssueService.getAllIssues()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        return new ApiResponse<>(
                "Issued books fetched successfully",
                issues,
                true
        );
    }

    // GET BY STATUS
    @GetMapping("/status/{status}")
    public ApiResponse<List<BookIssueDTO>> getByStatus(@PathVariable String status) {

        List<BookIssueDTO> issues = bookIssueService.getByStatus(status)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        return new ApiResponse<>(
                "Filtered issued books fetched successfully",
                issues,
                true
        );
    }

    // ==========================
    // ENTITY → DTO CONVERTER
    // ==========================
    private BookIssueDTO convertToDTO(BookIssue issue) {

        BookIssueDTO dto = new BookIssueDTO();

        dto.setId(issue.getId());
        dto.setBookId(issue.getBookId());
        dto.setMemberId(issue.getMemberId());
        dto.setIssueDate(issue.getIssueDate());
        dto.setDueDate(issue.getDueDate());
        dto.setReturnDate(issue.getReturnDate());
        dto.setStatus(issue.getStatus());

        return dto;
    }
}