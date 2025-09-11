package com.librarymanagementsystem.Library_Managament_System.controller;

import com.librarymanagementsystem.Library_Managament_System.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    // constructor with some sample data
    public BookController() {
        books.add(new Book(1, "Spring in Action", "Craig Walls"));
        books.add(new Book(2, "Clean Code", "Robert C. Martin"));
    }

    // GET all books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // GET book by id
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // POST add new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        books.add(book);
        return book;
    }
}