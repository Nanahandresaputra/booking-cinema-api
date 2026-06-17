package com.bookingcinema.api.services;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bookingcinema.api.config.SecurityConfig;
import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.entity.UserEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder pwEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder pwEncoder) {
        this.userRepository = userRepository;
        this.pwEncoder = pwEncoder;
    }

    public List<ResponseUserDto> getManyUsers(Pageable pageable) {
        Page<UserEntity> users = userRepository.findAll(pageable);

        return users
                .stream().map(user -> ResponseUserDto.builder().id(user.getId()).name(user.getName())
                        .email(user.getEmail()).role(user.getRole()).build())
                .collect(Collectors.<ResponseUserDto>toList());
    }

    public ResponseUserDto getOneUserByEmail(String email){
        UserEntity user = userRepository.findByEmail(email).orElseThrow((() -> new ResourceNotFoundException()));

        return ResponseUserDto.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).role(user.getRole()).build();
    }

    public String crateUserForAdmin(RequestUserDto request) {
        UserEntity user = new UserEntity();

        byte[] rawPw = Base64.getDecoder().decode(request.getPassword());

        String decodePw = new String(rawPw);

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(pwEncoder.encode(decodePw));
        user.setRole("admin");

        userRepository.save(user);

        return "Success";
    }

}
