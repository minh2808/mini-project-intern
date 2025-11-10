package com.mini.service.impl;

import com.mini.dto.request.UserRequestDto;
import com.mini.dto.response.UserResponseDto;
import com.mini.entity.UserEntity;
import com.mini.exception.IdInvalidExceptionHandler;
import com.mini.exception.UserAlreadyExistExceptionHandler;
import com.mini.mapper.UserMapper;
import com.mini.repository.UserRepository;
import com.mini.service.UserService;
import com.mini.specifications.UserSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper ;



    @Override
    public Page<UserResponseDto> getAllUsers(String pageSize, String limit, String fullName) {
        Specification<UserEntity> spec = (root, query, cb) -> cb.conjunction();
        if (fullName != null) {
            spec = spec.and(UserSpecification.getUserByName(fullName));
        }

        PageRequest pageRequest = PageRequest.of(Integer.parseInt(pageSize)-1, Integer.parseInt(limit));
        return userRepository.findAll(spec , pageRequest)
                .map(userEntity -> userMapper.toUserResponseDto(userEntity)) ;
    }

    @Override
    public UserResponseDto getUserById(String id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(
                        () -> new IdInvalidExceptionHandler(" Không tìm thấy User có id là" + id)
                );

        return userMapper.toUserResponseDto(userEntity);
    }



    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) throws UserAlreadyExistExceptionHandler {

        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new UserAlreadyExistExceptionHandler("Email đã tồn tại") ;
        }
        if ( userRepository.existsByUserName(userRequestDto.getUserName())) {
            throw new UserAlreadyExistExceptionHandler("UserName đã tồn tại") ;
        }


        return userMapper.toUserResponseDto(userRepository.save(userMapper.toUserEntity(userRequestDto)));
    }




}
