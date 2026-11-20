package com.bookingcinema.api.services;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestLoginDto;
import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.entity.UserEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.UserRepository;

@Service
public class AuthService {

        private final UserRepository userRepository;

        private final PasswordEncoder pwEncoder;

        private final AuthenticationManager authenticationManager;

        public AuthService(UserRepository userRepository,
                        AuthenticationManager authenticationManager, PasswordEncoder pwEncoder) {
                this.userRepository = userRepository;
                this.authenticationManager = authenticationManager;
                this.pwEncoder = pwEncoder;
        }

        public ResponseUserDto login(RequestLoginDto request) {

                byte[] rawPw = Base64.getDecoder().decode(request.getPassword());

                String decodePw = new String(rawPw, StandardCharsets.UTF_8);

                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(request.getEmail(), decodePw));

                UserEntity user = userRepository.findByEmail(request.getEmail())
                                .orElseThrow(ResourceNotFoundException::new);

                return ResponseUserDto.builder().id(user.getId()).email(user.getEmail())
                                .name(user.getName()).role(user.getRole()).build();
        }

        @Transactional
        public String registerCustomer(RequestUserDto request) {
                UserEntity user = new UserEntity();

                byte[] rawPw = Base64.getDecoder().decode(request.getPassword());

                String decodePw = new String(rawPw, StandardCharsets.UTF_8);

                user.setName(request.getName());
                user.setEmail(request.getEmail());
                user.setPassword(pwEncoder.encode(decodePw));
                user.setRole(ConstantValue.USER_ROLE.CUSTOMER.getValue());
                user.setIsActive(true);

                userRepository.save(user);

                return "Success";
        }
}
