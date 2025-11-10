package com.mini.service;

import com.mini.dto.request.UserRequestDto;
import com.mini.dto.response.UserResponseDto;
import com.mini.exception.UserAlreadyExistExceptionHandler;
import org.springframework.data.domain.Page;

public interface UserService {

    public UserResponseDto getUserById (String id ) ;

    public Page<UserResponseDto> getAllUsers (String pageSize , String limit , String fullName );
    public UserResponseDto createUser( UserRequestDto userRequestDto ) throws UserAlreadyExistExceptionHandler;
}
