package com.springboot.book.service;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.exception.ResourceNotFoundException;
import com.springboot.book.mapper.BookMapper;
import com.springboot.book.model.Book;
import com.springboot.book.repository.BookRepository;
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
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book Id Invalid"));

        return BookMapper.convertEntityToDto(book);
    }

    public BookRespDto getByIsbn(String isbn) {
        Book book = bookRepository.findByISBN(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("ISBN Invalid"));

        return BookMapper.convertEntityToDto(book);
    }

    public List<BookRespDto> getAll(int page, int size) {
        // Create pageable to pass on
        Pageable pageable = PageRequest.of(page, size);
        // Get Page<> from db call
        Page<Book> pageContent= bookRepository.findAll(pageable);
        // Get list of books from Page<>
        List<Book> list = pageContent.getContent();

        return list
                .stream()
                .map(BookMapper::convertEntityToDto)
                .toList();

    }
}
