package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.BookDTO;
import com.library.librarymanagementsystem.model.Book;
import com.library.librarymanagementsystem.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // CREATE BOOK
    @PostMapping
    public ApiResponse<BookDTO> addBook(@RequestBody Book book) {

        Book saved = bookService.addBook(book);
        BookDTO dto = convertToDTO(saved);

        return new ApiResponse<>(
                "Book created successfully",
                dto,
                true
        );
    }

    // GET ALL BOOKS
    @GetMapping
    public ApiResponse<List<BookDTO>> getAllBooks() {

        List<BookDTO> books = bookService.getAllBooks()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        return new ApiResponse<>(
                "Books fetched successfully",
                books,
                true
        );
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public ApiResponse<BookDTO> getBookById(@PathVariable Long id) {

        Book book = bookService.getBookById(id);

        return new ApiResponse<>(
                "Book fetched successfully",
                convertToDTO(book),
                true
        );
    }

    // UPDATE BOOK
    @PutMapping("/{id}")
    public ApiResponse<BookDTO> updateBook(@PathVariable Long id,
                                           @RequestBody Book book) {

        Book updated = bookService.updateBook(id, book);

        return new ApiResponse<>(
                "Book updated successfully",
                convertToDTO(updated),
                true
        );
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return new ApiResponse<>(
                "Book deleted successfully",
                "Deleted",
                true
        );
    }

    // ==============================
    // ENTITY → DTO CONVERTER
    // ==============================
    private BookDTO convertToDTO(Book book) {

        BookDTO dto = new BookDTO();

        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setCategory(book.getCategory());
        dto.setQuantity(book.getQuantity());

        return dto;
    }
}