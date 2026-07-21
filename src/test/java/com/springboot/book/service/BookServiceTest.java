package com.springboot.book.service;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.exception.ResourceNotFoundException;
import com.springboot.book.mapper.BookMapper;
import com.springboot.book.model.Book;
import com.springboot.book.repository.BookRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @InjectMocks
    private BookService bookService;

    @Mock
    private BookRepository bookRepository;

    private Book book1;
    private BookReqDto bookReqDto;

    @BeforeEach
    void init() {
        book1 = new Book(
                1L,
                "The Dragon",
                "Milo",
                "9781234567890",
                2024,
                true,
                Instant.now(),
                Instant.now()
        );

        bookReqDto = new BookReqDto(
                "Updated Book Title",
                "Updated Author",
                "217483922002",
                2025
        );
    }

    @Test
    @DisplayName("Get : Successful")
    public void getTestPresent() {

        when(bookRepository.fetchById(1L)).thenReturn(Optional.of(book1));

        BookRespDto expected = BookMapper.convertEntityToDto(book1);

        BookRespDto result = bookService.get(1L);

        Assertions.assertEquals(expected, result);

        verify(bookRepository, times(1))
                .fetchById(1L);
    }

    @Test
    @DisplayName("Get : Id not present")
    public void getTestNotPresent() {

        when(bookRepository.fetchById(10L)).thenReturn(Optional.empty());

        Assertions.assertEquals("Book Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class, () -> bookService.get(10L)
                ).getMessage()
        );

        verify(bookRepository, times(1)).fetchById(10L);
    }

    @Test
    @DisplayName("Add : Successful")
    public void addTest() {

        BookReqDto request = new BookReqDto(
                "The Dragon",
                "Milo",
                "9781234567890",
                2024 );

        Book savedBook = new Book(
                1L,
                "The Dragon",
                "Milo",
                "9781234567890",
                2024,
                true,
                Instant.now(),
                Instant.now());

        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        BookRespDto result = bookService.add(request);

        Assertions.assertEquals(savedBook.getTitle(), result.title());
        Assertions.assertEquals(savedBook.getAuthor(), result.author());
        Assertions.assertEquals(savedBook.getISBN(), result.ISBN());
        Assertions.assertEquals(savedBook.getPublicationYear(), result.publicationYear());

        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Update : Successful")
    public void updateTest() {

        Book updatedBook = new Book(
                1L,
                "Updated Book Title",
                "Updated Author",
                "9781234567890",
                2025,
                true,
                Instant.now(),
                Instant.now()
        );

        when(bookRepository.fetchById(1L)).thenReturn(Optional.of(book1));

        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);

        BookRespDto result = bookService.update(1L, bookReqDto);

        Assertions.assertEquals(updatedBook.getTitle(), result.title());
        Assertions.assertEquals(updatedBook.getAuthor(), result.author());
        Assertions.assertEquals(updatedBook.getPublicationYear(), result.publicationYear());

        verify(bookRepository, times(1)).fetchById(1L);
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Update : Id not present")
    public void updateTestNotPresent() {

        when(bookRepository.fetchById(10L)).thenReturn(Optional.empty());


        Assertions.assertEquals("Book Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> bookService.update(10L, bookReqDto)
                ).getMessage()
        );

        verify(bookRepository, times(1)).fetchById(10L);
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    @DisplayName("Delete : Successful")
    public void deleteTestPresent() {

        when(bookRepository.fetchByISBN("9781234567890")).thenReturn(Optional.of(book1));

        bookService.delete("9781234567890");

        ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);

        verify(bookRepository, times(1)).save(bookCaptor.capture());

        Book savedBook = bookCaptor.getValue();
        Assertions.assertFalse(savedBook.isActive());

        verify(bookRepository, times(1)).fetchByISBN("9781234567890");
    }
}