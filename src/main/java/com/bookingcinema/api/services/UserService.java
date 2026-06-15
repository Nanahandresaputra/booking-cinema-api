package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bookingcinema.api.dto.response.UserResponseDto;
import com.bookingcinema.api.entity.UserEntity;
import com.bookingcinema.api.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserResponseDto> getManyUsers(Pageable pageable) {
        Page<UserEntity> users = userRepository.findAll(pageable);

        return users
                .stream().map(user -> UserResponseDto.builder().id(user.getId()).name(user.getName())
                        .email(user.getEmail()).role(user.getRole()).build())
                .collect(Collectors.<UserResponseDto>toList());
    }

}
