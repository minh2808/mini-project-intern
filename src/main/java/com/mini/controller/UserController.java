package com.mini.controller;

import com.mini.constant.ResponseMessage;
import com.mini.dto.request.UserRequestDto;
import com.mini.dto.response.ApiResponseDto;
import com.mini.dto.response.PageResponseDto;
import com.mini.dto.response.UserResponseDto;
import com.mini.exception.UserAlreadyExistExceptionHandler;
import com.mini.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/user-service/api/v1")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<PageResponseDto<?>> getAllUser(@RequestParam (value = "pageSize" , required = false , defaultValue = "1") String pageSize ,
                                                         @RequestParam (value = "limit" , required = false , defaultValue = "5") String limit ,
                                                         @RequestParam ( value = "fullName" , required = false  ) String fullName ) {

        Page <UserResponseDto> page = userService.getAllUsers(pageSize, limit, fullName) ;
        List<UserResponseDto> list = page.getContent() ;


        return ResponseEntity.status(HttpStatus.OK).body(
                PageResponseDto.<UserResponseDto>builder()
                        .total(page.getNumberOfElements())
                        .items(list)
                        .build()
        );
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponseDto<UserResponseDto>> getUser(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponseDto.<UserResponseDto>builder()
                        .success(true)
                        .message(ResponseMessage.GET_USER_SUCCESS.getMessage())
                        .data(userService.getUserById(id))
                        .build()
        );
    }


    @PostMapping ("/users")
    public ResponseEntity<ApiResponseDto<UserResponseDto>> createUser(@RequestBody @Valid UserRequestDto userRequestDto ) throws UserAlreadyExistExceptionHandler {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseDto.<UserResponseDto>builder()
                        .success(true)
                        .message(ResponseMessage.CREATE_USER_SUCCESS.getMessage())
                        .statusCode(ResponseMessage.CREATE_USER_SUCCESS.getHttpStatus().value())
                        .data(userService.createUser(userRequestDto))
                        .build()
        ) ;
    }










}
