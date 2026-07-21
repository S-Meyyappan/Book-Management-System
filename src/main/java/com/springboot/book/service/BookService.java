package com.springboot.book.service;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.exception.ResourceNotFoundException;
import com.springboot.book.mapper.BookMapper;
import com.springboot.book.model.Book;
import com.springboot.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book Id Invalid"));

        return BookMapper.convertEntityToDto(book);
    }

    public BookRespDto getByIsbn(String isbn) {
        Book book = bookRepository.findByISBN(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("ISBN Invalid"));

        return BookMapper.convertEntityToDto(book);
    }
}
