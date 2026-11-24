package com.bookingcinema.api.controller;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestAgeRatingDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseAgeRatingDto;
import com.bookingcinema.api.repository.AgeRatingRepository;
import com.bookingcinema.api.services.AgeRatingService;

@RestController
@RequestMapping("/age-rating")
public class AgeRatingController {

    private final AgeRatingService ageRatingService;
    private final AgeRatingRepository ageRatingRepository;

    public AgeRatingController(AgeRatingService ageRatingService, AgeRatingRepository ageRatingRepository

    ) {
        this.ageRatingService = ageRatingService;
        this.ageRatingRepository = ageRatingRepository;
    }

    @GetMapping
    public WebResponseDto<List<ResponseAgeRatingDto>> getAgeRatings(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "10") int pageSize) {

        List<ResponseAgeRatingDto> ageRatingsData = ageRatingService
                .getAgeRatings(PageRequest.of(pageNo - 1, pageSize));

        return WebResponseDto.<List<ResponseAgeRatingDto>>builder()
                .respCode(HttpStatus.OK.value())
                .data(ageRatingsData)
                .pageNo(pageNo)
                .pageSize(pageSize)
                .total(ageRatingRepository.count())
                .build();
    }

    @PostMapping
    public WebResponseDto<String> createAgeRating(
            @Validated(OnCreate.class) @ModelAttribute RequestAgeRatingDto request) {
        ageRatingService.createAgeRating(request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE).build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateAgeRating(
            @PathVariable String id, @ModelAttribute RequestAgeRatingDto request) {
        ageRatingService.updateAgeRating(id, request);

        return WebResponseDto.<String>builder().respCode(HttpStatus.OK.value()).message(ConstantValue.SUCCESS_MESSAGE).build();
    }
}
