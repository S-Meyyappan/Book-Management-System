package com.springboot.book.service;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.exception.ResourceNotFoundException;
import com.springboot.book.mapper.BookMapper;
import com.springboot.book.model.Book;
import com.springboot.book.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public BookRespDto add(BookReqDto bookReqDto) {
        // Get book from dto
        Book book = BookMapper.convertDtoToEntity(bookReqDto);
        // Set Active
        book.setActive(true);
        // add book
        book = bookRepository.save(book);
        // return dto of book
        return BookMapper.convertEntityToDto(book);
    }

    public BookRespDto get(long id) {
        Book book = bookRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book Id Invalid"));

        return BookMapper.convertEntityToDto(book);
    }

    public BookRespDto getByIsbn(String isbn) {
        Book book = bookRepository.fetchByISBN(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("ISBN Invalid"));

        return BookMapper.convertEntityToDto(book);
    }

    public List<BookRespDto> getAll(int page, int size) {
        // Create pageable to pass on
        Pageable pageable = PageRequest.of(page, size);
        // Get Page<> from db call
        Page<Book> pageContent= bookRepository.fetchAll(pageable);
        // Get list of books from Page<>
        List<Book> list = pageContent.getContent();

        return list
                .stream()
                .map(BookMapper::convertEntityToDto)
                .toList();

    }

    public BookRespDto update(long id, @Valid BookReqDto dto) {
        Book book = bookRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book Id Invalid"));

        // Don't modify ISBN
        book.setTitle(dto.title());
        book.setAuthor(dto.author());
        book.setPublicationYear(dto.publicationYear());
        // Save the book
        book = bookRepository.save(book);

        return BookMapper.convertEntityToDto(book);
    }

    public void delete(String isbn) {
        Book book = bookRepository.fetchByISBN(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("ISBN Invalid"));

        book.setActive(false);

        bookRepository.save(book);
    }
}
