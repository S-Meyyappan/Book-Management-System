package com.springboot.book.controller;

import com.springboot.book.dto.request.UserReqDto;
import com.springboot.book.dto.response.UserRespDto;
import com.springboot.book.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/add")
    public UserRespDto add(@Valid @RequestBody UserReqDto userReqDto){
        return userService.add(userReqDto);
    }
}
