package com.springboot.book.mapper;

import com.springboot.book.dto.request.BookReqDto;
import com.springboot.book.dto.response.BookRespDto;
import com.springboot.book.model.Book;

public class BookMapper {

    public static Book convertDtoToEntity(BookReqDto dto){
        Book book = new Book();
        book.setTitle(dto.title());
        book.setAuthor(dto.author());
        book.setISBN(dto.ISBN());
        book.setPublicationYear(dto.publicationYear());
        return book;
    }

    public static BookRespDto convertEntityToDto(Book book){
        return new BookRespDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getISBN(),
                book.getPublicationYear()
        );
    }
}
