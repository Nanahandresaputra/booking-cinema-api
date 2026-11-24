package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestLoginDto;
import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.services.AuthService;
import com.bookingcinema.api.utils.JwtTools;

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

    private final AuthService authService;

    private final JwtTools jwtTools;

    public AuthController(AuthService authService, JwtTools jwtTools) {
        this.authService = authService;
        this.jwtTools = jwtTools;
    }

    @PostMapping("/login")
    public WebResponseDto<String> authLogin(@RequestBody @Validated RequestLoginDto request) {

        ResponseUserDto authenticatedUser = authService.login(request);

        String jwtToken = jwtTools.generateToken(authenticatedUser.getEmail(), authenticatedUser.getName(),
                authenticatedUser.getId());

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .token(jwtToken)
                .build();
    }

    @PostMapping("/register")
    public WebResponseDto<String> authRegister(@RequestBody RequestUserDto request) {

        authService.registerCustomer(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @GetMapping("/check-auth")
    public ResponseEntity<?> checkAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(auth.getAuthorities());
    }
}
