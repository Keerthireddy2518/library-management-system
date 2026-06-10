package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.exception.BookNotFoundException;
import com.library.librarymanagementsystem.model.Book;
import com.library.librarymanagementsystem.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ADD BOOK
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // GET ALL BOOKS
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // GET BOOK BY ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + id));
    }

    // UPDATE BOOK
    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + id));

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(existingBook);
    }

    // REDUCE STOCK (ISSUE BOOK)
    public void reduceQuantity(Long bookId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + bookId));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book is not available (Out of stock)");
        }

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);
    }

    // INCREASE STOCK (RETURN BOOK)
    public void increaseQuantity(Long bookId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + bookId));

        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);
    }

    // DELETE BOOK
    public void deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException("Book not found with id: " + id);
        }

        bookRepository.deleteById(id);
    }
}