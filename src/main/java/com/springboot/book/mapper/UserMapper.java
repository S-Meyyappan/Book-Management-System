package com.springboot.book.mapper;

import com.springboot.book.dto.request.UserReqDto;
import com.springboot.book.dto.response.UserRespDto;
import com.springboot.book.model.User;

public class UserMapper {

    public static User covertDtoToEntity(UserReqDto dto){
        User user = new User();
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setRole(dto.role());
        return user;
    }

    public static UserRespDto covertEntityToDto(User user){
        return new UserRespDto(
                user.getId(),
                user.getEmail(),
                user.getRole()
        );
    }
}
