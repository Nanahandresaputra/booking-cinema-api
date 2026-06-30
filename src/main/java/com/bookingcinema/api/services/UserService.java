package com.bookingcinema.api.services;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.entity.UserEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    private final PasswordEncoder pwEncoder;

    public UserService(UserRepository userRepository, @Lazy PasswordEncoder pwEncoder) {
        this.userRepository = userRepository;
        this.pwEncoder = pwEncoder;
    }

    public List<ResponseUserDto> getManyUsers(Pageable pageable) {
        Page<UserEntity> users = userRepository.findAll(pageable);

        return users
                .stream().map(user -> ResponseUserDto.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .email(user.getEmail()).role(user.getRole())
                        .isActive(user.getIsActive())
                        .build())
                .collect(Collectors.<ResponseUserDto>toList());
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        UserEntity user = userRepository.findByEmail(email).orElseThrow((() -> new ResourceNotFoundException()));

        UserDetails userDetails = User.withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();

        return userDetails;
    }

    @Transactional
    public String crateUserForAdmin(RequestUserDto request) {
        UserEntity user = new UserEntity();

        byte[] rawPw = Base64.getDecoder().decode(request.getPassword());

        String decodePw = new String(rawPw, StandardCharsets.UTF_8);

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(pwEncoder.encode(decodePw));
        user.setRole("admin");
        user.setIsActive(request.getIsActive());

        userRepository.save(user);

        return "Success";
    }

}
