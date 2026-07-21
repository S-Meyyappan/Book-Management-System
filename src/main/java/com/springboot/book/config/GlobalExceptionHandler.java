package com.springboot.book.config;

import com.springboot.book.dto.response.ErrorRespDto;
import com.springboot.book.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        BindingResult bindingResult = e.getBindingResult();
        List<FieldError> list = bindingResult.getFieldErrors();

        Map<String, String> map = list.
                stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (msg1, msg2) -> msg1+", "+msg2
                ));

        return ResponseEntity
                .badRequest()
                .body(map);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorRespDto> handleResourceNotFoundException(ResourceNotFoundException e){
        return ResponseEntity
                .badRequest()
                .body(
                        new ErrorRespDto(e.getMessage())
                );

    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorRespDto> handleUsernameNotFoundException(UsernameNotFoundException e){
        return ResponseEntity
                .badRequest()
                .body(
                        new ErrorRespDto(e.getMessage())
                );

    }
}
