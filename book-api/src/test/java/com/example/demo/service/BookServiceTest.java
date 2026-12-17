package com.example.demo.service;

import com.example.demo.dto.BookDTO;
import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {
    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void whenFindAll_shouldReturnList() {
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Book book = new Book();
            book.setId((long) i);
            book.setTitle("Title " + i);
            book.setAuthor("Author " + i);
            book.setPrice(10.0 + i);
            books.add(book);
        }

        when(bookRepository.findAll()).thenReturn(books);
        List<BookDTO> bookDTOs = bookService.findAll();

        assertEquals(10, bookDTOs.size());
        assertEquals("Title 0", bookDTOs.getFirst().getTitle());
        assertEquals("Author 0", bookDTOs.getFirst().getAuthor());
        assertEquals(10.0, bookDTOs.getFirst().getPrice());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void whenCreateBook_shouldSaveAndReturnBook() {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setTitle("Title");
        bookDTO.setAuthor("Author");
        bookDTO.setPrice(10.0);

        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setPrice(bookDTO.getPrice());

        when(bookRepository.save(any(Book.class))).thenReturn(book);
        Book createdBook = bookService.createBook(bookDTO);

        assertEquals("Title", createdBook.getTitle());
        assertEquals("Author", createdBook.getAuthor());
        assertEquals(10.0, createdBook.getPrice());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void whenFindById_shouldReturnBook() {
        Book book = new Book();
        book.setId(1L);
        book.setTitle("Title");
        book.setAuthor("Author");
        book.setPrice(10.0);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Book foundBook = bookService.findById(1L);

        assertEquals(1L, foundBook.getId());
        assertEquals("Title", foundBook.getTitle());
        assertEquals("Author", foundBook.getAuthor());
        assertEquals(10.0, foundBook.getPrice());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void whenUpdateBook_shouldUpdateAndReturnBook() {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setTitle("Updated Title");
        bookDTO.setAuthor("Updated Author");
        bookDTO.setPrice(20.0);

        Book book = new Book();
        book.setId(1L);
        book.setTitle("Title");
        book.setAuthor("Author");
        book.setPrice(10.0);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(book)).thenReturn(book);

        Book updatedBook = bookService.updateBook(1L, bookDTO);

        assertEquals(1L, updatedBook.getId());
        assertEquals("Updated Title", updatedBook.getTitle());
        assertEquals("Updated Author", updatedBook.getAuthor());
        assertEquals(20.0, updatedBook.getPrice());
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void whenDeleteBook_shouldDeleteBook() {
        Book book = new Book();
        book.setId(1L);
        book.setTitle("Title");
        book.setAuthor("Author");
        book.setPrice(10.0);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        bookService.deleteBook(1L);

        verify(bookRepository, times(1)).delete(book);
    }
}
