package com.springboot.book.controller;

import com.springboot.book.dto.request.UserReqDto;
import com.springboot.book.dto.response.TokenDto;
import com.springboot.book.model.User;
import com.springboot.book.service.UserService;
import com.springboot.book.utility.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")

public class AuthController {

    private final UserService userService;
    private final JwtUtility jwtUtility;

    @PostMapping("/admin/add")
    public void add(@RequestBody UserReqDto userReqDto){
        userService.add(userReqDto);
    }

    // Before the user hits this /login api here in controller, spring would have already checked credentials
    // As it first checks UsernamePasswordAuthenticationFilter inside the SecurityFilterChain
    @PostMapping("/login")
    public TokenDto login(Principal principal){
        String username = principal.getName();

        // Generate JWT token
        String token = jwtUtility.generateToken(username);

        // Load userdetails to pass on role
        User user = userService.loadUserByUsername(username);

        return new TokenDto(
                token,
                jwtUtility.extractExpiration(token).toString(),
                user.getRole().toString()
        );
    }
}
