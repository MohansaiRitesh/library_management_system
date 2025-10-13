package com.librarymanagementsystem.Library_Managament_System.service;

import com.librarymanagementsystem.Library_Managament_System.dto.BookDTO;
import com.librarymanagementsystem.Library_Managament_System.exception.BookNotFoundException;
import com.librarymanagementsystem.Library_Managament_System.exception.DuplicateIsbnException;
import com.librarymanagementsystem.Library_Managament_System.model.Book;
import com.librarymanagementsystem.Library_Managament_System.model.Category;
import com.librarymanagementsystem.Library_Managament_System.repository.BookRepository;
import com.librarymanagementsystem.Library_Managament_System.repository.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Book createBook(@Valid Book book) {
        // ISBN must be unique
        Optional<Book> existingBook = bookRepository.findAll().stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(book.getIsbn()))
                .findFirst();

        if (existingBook.isPresent()) {
            throw new DuplicateIsbnException("Book with ISBN " + book.getIsbn() + " already exists");
        }

        return bookRepository.save(book);
    }

    public BookDTO getBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        return mapToDTO(book);
    }

    public Page<BookDTO> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable).map(this::mapToDTO);
    }

    public BookDTO updateBook(Long id, Book updatedBook) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());

        if (updatedBook.getCategory() != null) {
            Category category = categoryRepository.findById(updatedBook.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            book.setCategory(category);
        }

        Book savedBook = bookRepository.save(book);
        return mapToDTO(savedBook);
    }

    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        bookRepository.delete(book);
    }

    // Search by Title
    public Page<BookDTO> searchByTitle(String title, Pageable pageable) {
        return bookRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(this::mapToDTO);
    }

    // Search by Author
    public Page<BookDTO> searchByAuthor(String author, Pageable pageable) {
        return bookRepository.findByAuthorContainingIgnoreCase(author, pageable)
                .map(this::mapToDTO);
    }

    // Search by Category
    public Page<BookDTO> searchByCategory(Long categoryId, Pageable pageable) {
        return bookRepository.findByCategory_Id(categoryId, pageable)
                .map(this::mapToDTO);
    }

    private BookDTO mapToDTO(Book book) {
        return new BookDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory() != null ? book.getCategory().getId() : null
        );
    }
}