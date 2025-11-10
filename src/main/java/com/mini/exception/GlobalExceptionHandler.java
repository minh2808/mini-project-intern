package com.mini.exception;

import com.mini.constant.ResponseMessage;
import com.mini.dto.response.ApiResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler ( value = MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDto<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        Map<String , String> fieldErrors = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach((error) -> {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }) ;
        return ResponseEntity.badRequest().body(
                ApiResponseDto.builder()
                        .success(false)
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .message(ResponseMessage.CREATE_USER_FAIL.getMessage())
                        .errors(fieldErrors)
                        .build()
        ) ;
    }

    @ExceptionHandler ( value = UserAlreadyExistExceptionHandler.class)
    public ResponseEntity<ApiResponseDto<?>> handleUserAlreadyExistException(UserAlreadyExistExceptionHandler handler) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ApiResponseDto.builder()
                        .success(false)
                        .statusCode(HttpStatus.CONFLICT.value())
                        .message(handler.getMessage())
                        .build()
        ) ;
    }

    @ExceptionHandler ( value = IdInvalidExceptionHandler.class)
    public ResponseEntity<ApiResponseDto<?>> handleIdInvalidException(IdInvalidExceptionHandler handler) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ApiResponseDto.builder()
                        .success(false)
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .message(handler.getMessage())
                        .build()
        );

    }
}
