package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestStudioDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.services.StudioService;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/studio")
public class StudioController {

    private final StudioService studioService;

    public StudioController(StudioService studioService) {
        this.studioService = studioService;
    }

    @PostMapping
    public WebResponseDto<String> postMethodName(@RequestBody @Validated(OnCreate.class) RequestStudioDto request) {

        studioService.createStudio(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateMethodName(
            @PathVariable String id,
            @RequestBody RequestStudioDto request) {

        studioService.updateStudio(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

}
