package com.springboot.book.controller;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/add")
    public BookRespDto add (@Valid @RequestBody BookReqDto bookReqDto){
        return bookService.add(bookReqDto);
    }
}
