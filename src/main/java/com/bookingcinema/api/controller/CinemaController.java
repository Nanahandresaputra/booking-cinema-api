package com.bookingcinema.api.controller;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestCinemaDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseCinemaDto;
import com.bookingcinema.api.repository.CinemaRepository;
import com.bookingcinema.api.services.CinemaService;

@RestController
@RequestMapping("/cinema")
public class CinemaController {

    private final CinemaService cinemaService;

    private final CinemaRepository cinemaRepository;

    public CinemaController(CinemaService cinemaService, CinemaRepository cinemaRepository) {
        this.cinemaService = cinemaService;
        this.cinemaRepository = cinemaRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseCinemaDto>> getMethodName(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {

        List<ResponseCinemaDto> cinemaDatas = cinemaService.getCinemas(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseCinemaDto>>builder()
                .respCode(HttpStatus.OK.value())
                .pageNo(pageNo)
                .pageSize(pageSize)
                .total(cinemaRepository.count())
                .data(cinemaDatas)
                .build();
    }

    @PostMapping
    public WebResponseDto<String> createCinema(
            @RequestBody @Validated(OnCreate.class) RequestCinemaDto request) {

        cinemaService.createCinema(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateCinema(
            @PathVariable String id,
            @RequestBody RequestCinemaDto request) {

        cinemaService.updateCinema(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

}
