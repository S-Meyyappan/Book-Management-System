package com.springboot.book.controller;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/add")
    public BookRespDto add (@Valid @RequestBody BookReqDto bookReqDto){
        return bookService.add(bookReqDto);
    }

    @GetMapping("/get-by/{id}")
    public BookRespDto get (@PathVariable long id){
        return bookService.get(id);
    }

    @GetMapping("/get-by/isbn")
    public BookRespDto getByIsbn (@RequestParam String Isbn){
        return bookService.getByIsbn(Isbn);
    }

    @GetMapping("/get-all")
    public List<BookRespDto> getAll (@RequestParam(required = false, defaultValue = "0") int page,
                                     @RequestParam(required = false, defaultValue = "25") int size){
        return bookService.getAll(page, size);
    }

    @PutMapping("/update/{id}")
    public BookRespDto add (@PathVariable long id,
                            @Valid @RequestBody BookReqDto bookReqDto){
        return bookService.update(id, bookReqDto);
    }
}
