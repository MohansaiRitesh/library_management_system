package com.librarymanagementsystem.Library_Managament_System.controller;

import com.librarymanagementsystem.Library_Managament_System.dto.ApiResponse;
import com.librarymanagementsystem.Library_Managament_System.dto.BookDTO;
import com.librarymanagementsystem.Library_Managament_System.model.Book;
import com.librarymanagementsystem.Library_Managament_System.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    //Create Book
    @PostMapping("/postbook")
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @RequestBody Book book) {
        Book savedBook = bookService.createBook(book);
        return ResponseEntity.ok(new ApiResponse<>("success", "Book created successfully", savedBook));
    }

    //Get all Books
    @GetMapping("/allbooks")
    public ResponseEntity<ApiResponse<Page<BookDTO>>> getAllBooks(Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Books fetched", bookService.getAllBooks(pageable)));
    }

    //Get Book by ID
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<ApiResponse<BookDTO>> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Book found", bookService.getBook(id)));
    }

    //Update Book
    @PutMapping("/updatebook/{id}")
    public ResponseEntity<ApiResponse<BookDTO>> updateBook(@PathVariable Long id, @Valid @RequestBody Book updatedBook) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Book updated successfully", bookService.updateBook(id, updatedBook)));
    }

    //Delete Book
    @DeleteMapping("/deletebook/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(new ApiResponse<>("success", "Book deleted successfully", null));
    }

    //Search by Title
    @GetMapping("/search/title")
    public ResponseEntity<ApiResponse<Page<BookDTO>>> searchByTitle(
            @RequestParam String title, Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Books fetched", bookService.searchByTitle(title, pageable)));
    }

    //Search by Author
    @GetMapping("/search/author")
    public ResponseEntity<ApiResponse<Page<BookDTO>>> searchByAuthor(
            @RequestParam String author, Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Books fetched", bookService.searchByAuthor(author, pageable)));
    }

    //Search by Category
    @GetMapping("/search/category")
    public ResponseEntity<ApiResponse<Page<BookDTO>>> searchByCategory(
            @RequestParam Long categoryId, Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>("success", "Books fetched", bookService.searchByCategory(categoryId, pageable)));
    }
}