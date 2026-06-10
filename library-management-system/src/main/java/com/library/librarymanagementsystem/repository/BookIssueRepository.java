package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    List<BookIssue> findByStatus(String status);

    List<BookIssue> findByBookId(Long bookId);

    List<BookIssue> findByMemberId(Long memberId);

    Optional<BookIssue> findByBookIdAndMemberIdAndStatus(
            Long bookId,
            Long memberId,
            String status
    );

    // 📊 Analytics (IMPORTANT)
    long countByStatus(String status);
}