package com.library.librarymanagementsystem.exception;

import com.library.librarymanagementsystem.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // HANDLE BOOK NOT FOUND
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleBookNotFound(BookNotFoundException ex) {

        ApiResponse<String> response =
                new ApiResponse<>(ex.getMessage(), null, false);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // HANDLE MEMBER NOT FOUND
    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleMemberNotFound(MemberNotFoundException ex) {

        ApiResponse<String> response =
                new ApiResponse<>(ex.getMessage(), null, false);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // HANDLE ISSUE NOT FOUND
    @ExceptionHandler(IssueNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleIssueNotFound(IssueNotFoundException ex) {

        ApiResponse<String> response =
                new ApiResponse<>(ex.getMessage(), null, false);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // HANDLE ALL OTHER ERRORS
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGenericException(Exception ex) {

        ApiResponse<String> response =
                new ApiResponse<>("Something went wrong: " + ex.getMessage(), null, false);

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}