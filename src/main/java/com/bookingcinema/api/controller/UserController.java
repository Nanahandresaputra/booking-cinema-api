package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.response.UserResponseDto;
import com.bookingcinema.api.services.UserService;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class UserController {

    private final UserService userService;

    
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    public WebResponseDto<List<UserResponseDto>> getUsers(
        @RequestParam(required = false, defaultValue = "") int pageNo,
        @RequestParam(required = false, defaultValue = "") int pageSize
    ) {

        List<UserResponseDto> users = userService.getManyUsers(PageRequest.of(pageNo, pageSize));

        return WebResponseDto.<List<UserResponseDto>>builder().respCode(HttpStatus.OK.value()).data(users).build();
    }
    
}
