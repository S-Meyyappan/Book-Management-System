package com.springboot.book.dto.response;

import com.springboot.book.enums.Role;

public record UserRespDto(
        long id,
        String email,
        Role role
) {
}
