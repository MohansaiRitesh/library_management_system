package com.librarymanagementsystem.Library_Managament_System.service;

import com.librarymanagementsystem.Library_Managament_System.dto.BookDTO;
import com.librarymanagementsystem.Library_Managament_System.exception.BookNotFoundException;
import com.librarymanagementsystem.Library_Managament_System.model.Book;
import com.librarymanagementsystem.Library_Managament_System.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        book = new Book();
        book.setId(1L);
        book.setTitle("Spring Boot in Action");
        book.setAuthor("Craig Walls");
        book.setIsbn("SB001");
    }

    @Test
    void testGetBook_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        BookDTO result = bookService.getBook(1L); // use getBook() instead of getBookEntity()
        assertNotNull(result);
        assertEquals("Craig Walls", result.author());
    }

    @Test
    void testGetBook_NotFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.getBook(1L));
    }

    @Test
    void testCreateBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book result = bookService.createBook(book);
        assertEquals("Spring Boot in Action", result.getTitle());
    }
}