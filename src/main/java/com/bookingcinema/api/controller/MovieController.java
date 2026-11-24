package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestMovieDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseMovieDto;
import com.bookingcinema.api.repository.MovieRepository;
import com.bookingcinema.api.services.MovieService;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/movie")
public class MovieController {

    private final MovieService movieService;

    private final MovieRepository movieRepository;

    public MovieController(MovieService movieService, MovieRepository movieRepository) {
        this.movieService = movieService;
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseMovieDto>> getMovies(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {
        List<ResponseMovieDto> movieDatas = movieService.getMovies(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseMovieDto>>builder().respCode(HttpStatus.OK.value())
                .pageNo(pageNo)
                .pageSize(pageSize)
                .total(movieRepository.count())
                .data(movieDatas)
                .build();
    }

    @GetMapping("/{id}")
    public WebResponseDto<ResponseMovieDto> getMethodName(
            @PathVariable String id) {

        ResponseMovieDto movieData = movieService.getMovieDetail(id);

        return WebResponseDto.<ResponseMovieDto>builder().respCode(HttpStatus.OK.value())
                .data(movieData)
                .build();
    }

    @PostMapping
    public WebResponseDto<String> postMethodName(@Validated(OnCreate.class) @ModelAttribute RequestMovieDto request) {

        movieService.createMovie(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE).build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateMovieData(@PathVariable String id, @ModelAttribute RequestMovieDto request) {

        movieService.updateMovie(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE).build();
    }

}
