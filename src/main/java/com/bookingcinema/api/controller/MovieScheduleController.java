package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestMovieScheduleDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleDto;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.services.MovieScheduleService;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/movie-schedule")
public class MovieScheduleController {
    private final MovieScheduleService movieScheduleService;
    private final MovieScheduleRepository movieScheduleRepository;

    public MovieScheduleController(MovieScheduleService movieScheduleService,
            MovieScheduleRepository movieScheduleRepository) {
        this.movieScheduleService = movieScheduleService;
        this.movieScheduleRepository = movieScheduleRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseMovieScheduleDto>> getMovieScheduleListPortal(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {

        List<ResponseMovieScheduleDto> movieSchedule = movieScheduleService
                .getMovieSchedulesListPortal(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseMovieScheduleDto>>builder()
                .respCode(HttpStatus.OK.value())
                .pageNo(pageNo)
                .pageSize(pageSize)
                .total(movieScheduleRepository.count())
                .data(movieSchedule)
                .build();
    }

    @PostMapping
    public WebResponseDto<String> createMovieSchedule(@RequestBody @Validated(OnCreate.class) RequestMovieScheduleDto request) {

        String crateMovie = movieScheduleService.createMovieSchedule(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(crateMovie).build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateMovieSchedule(@PathVariable String id, @RequestBody RequestMovieScheduleDto request) {

        String updateMovie = movieScheduleService.updateMovieSchedule(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(updateMovie).build();
    }


}
