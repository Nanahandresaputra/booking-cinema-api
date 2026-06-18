package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestLoginDto;
import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.services.AuthService;
import com.bookingcinema.api.services.JwtService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public WebResponseDto<String> authLogin(@RequestBody @Validated RequestLoginDto request) {

        ResponseUserDto authenticatedUser = authService.login(request);

        String jwtToken = jwtService.generateToken(authenticatedUser.getEmail());

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message("Success").token(jwtToken)
                .build();
    }

    @PostMapping("/register")
    public WebResponseDto<String> authRegister(@RequestBody RequestUserDto request) {

        String registerSucces = authService.registerCustomer(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(registerSucces).build();
    }

    @GetMapping("/check-auth")
    public ResponseEntity<?> checkAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("USER LOGIN: " + auth.getName());
        System.out.println("AUTHORITIES KAMU: " + auth.getAuthorities());
        return ResponseEntity.ok(auth.getAuthorities());
    }

}
