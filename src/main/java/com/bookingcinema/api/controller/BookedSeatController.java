package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.response.ResponseBookedSeatDto;
import com.bookingcinema.api.services.BookedSeatService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/booked-seat")
public class BookedSeatController {
    private final BookedSeatService bookedSeatService;

    public BookedSeatController(BookedSeatService bookedSeatService) {
        this.bookedSeatService = bookedSeatService;
    }

    @GetMapping("/{movieScheduleId}")
    public WebResponseDto<List<ResponseBookedSeatDto>> getBookedSeatByMovieSchedule(
            @PathVariable String movieScheduleId) {
        List<ResponseBookedSeatDto> bookSeatData = bookedSeatService.getBookedSeats(movieScheduleId);

        return WebResponseDto.<List<ResponseBookedSeatDto>>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .data(bookSeatData)
                .build();
    }

}
