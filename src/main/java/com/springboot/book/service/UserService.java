package com.springboot.book.service;

import com.springboot.book.dto.request.UserReqDto;
import com.springboot.book.dto.response.UserRespDto;
import com.springboot.book.mapper.UserMapper;
import com.springboot.book.model.User;
import com.springboot.book.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRespDto add(UserReqDto userReqDto) {
        // Get user from dto
        User user = UserMapper.covertDtoToEntity(userReqDto);

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set user active
        user.setActive(true);

        //Save user
        user = userRepository.save(user);

        return UserMapper.covertEntityToDto(user);
    }

    public User loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Credentials Invalid"));
        return user;
    }
}
