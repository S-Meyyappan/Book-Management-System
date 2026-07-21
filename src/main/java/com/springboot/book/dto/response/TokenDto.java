package com.springboot.book.dto.response;

public record TokenDto(
        String token,
        String expiry,
        String role
) {
}
