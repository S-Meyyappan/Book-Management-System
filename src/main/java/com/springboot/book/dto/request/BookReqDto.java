package com.springboot.book.dto.request;

import jakarta.validation.constraints.*;

public record BookReqDto(
        @NotBlank(message = "Field cannot be null")
        String title,
        @NotBlank(message = "Field cannot be null")
        String author,
        @NotBlank(message = "Field cannot be null")
        String ISBN,
        @NotNull(message = "Field cannot be null")
        @Min(value = 1200, message = "Enter a valid 4-digit year")
        @Max(value = 3000, message = "Enter a valid 4-digit year")
        Integer publicationYear
) {
}
