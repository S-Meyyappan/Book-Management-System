package com.springboot.book.dto.request;

import com.springboot.book.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserReqDto(
        @NotBlank(message = "Field cannot be empty")
        String email,

        @NotBlank(message = "Field cannot be empty")
        @Pattern(regexp = "(?=.*\\d).+", message = "Must contain at least one number")
        @Pattern(regexp = "(?=.*\\W).+", message = "Must contain at least one special symbol")
        @Size(min = 6, max = 15, message = "Password must be within 6 to 15 chars")
        String password,

        @NotNull(message = "Field cannot be empty")
        Role role
) {
}
