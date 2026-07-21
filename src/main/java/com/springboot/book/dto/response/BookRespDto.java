package com.springboot.book.dto.response;

public record BookRespDto(
        Long id,
        String title,
        String author,
        String ISBN,
        int publicationYear
) {
}
