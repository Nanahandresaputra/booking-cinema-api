package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestUserDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseUserDto;
import com.bookingcinema.api.exception.GlobalExceptionHandler;
import com.bookingcinema.api.repository.UserRepository;
import com.bookingcinema.api.services.UserService;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;
    // private final JwtAuthFilter

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseUserDto>> getUsers(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {
        List<ResponseUserDto> users = userService.getManyUsers(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseUserDto>>builder().respCode(HttpStatus.OK.value()).message("Success")
                .pageNo(pageNo).pageSize(pageSize).total(userRepository.count()).data(users).build();
    }

    @PostMapping
    public WebResponseDto<String> postMethodName(@RequestBody @Validated(OnCreate.class) RequestUserDto request) {

        String user = userService.crateUserForAdmin(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(user).build();
    }

}
