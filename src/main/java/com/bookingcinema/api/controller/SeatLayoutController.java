package com.bookingcinema.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.ReequestSeatLayoutBulkDto;
import com.bookingcinema.api.dto.request.RequestSeatLayoutDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponseSeatLayoutDto;
import com.bookingcinema.api.repository.SeatLayoutRepository;
import com.bookingcinema.api.services.SeatLayoutService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/seat-layout")
public class SeatLayoutController {
    private final SeatLayoutService seatLayoutService;
    private final SeatLayoutRepository seatLayoutRepository;

    public SeatLayoutController(SeatLayoutService seatLayoutService, SeatLayoutRepository seatLayoutRepository) {
        this.seatLayoutService = seatLayoutService;
        this.seatLayoutRepository = seatLayoutRepository;
    }

    @GetMapping("/{studioId}")
    public WebResponseDto<List<ResponseSeatLayoutDto>> getSeatDataByStudio(@PathVariable("studioId") String studiId) {
        List<ResponseSeatLayoutDto> seatLayoutDatas = seatLayoutService.getSeatLayoutByStudio(studiId);
        return WebResponseDto.<List<ResponseSeatLayoutDto>>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .total(seatLayoutRepository.count())
                .data(seatLayoutDatas)
                .build();
    }

    @PostMapping
    public WebResponseDto<String> createSeatDataByStudio(
            @RequestBody @Validated(OnCreate.class) ReequestSeatLayoutBulkDto request) {
        seatLayoutService.createSeatLayout(request);

        return WebResponseDto.<String>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @PatchMapping("/{id}")
    public WebResponseDto<String> updateSeatLayout(@PathVariable String id, @RequestBody RequestSeatLayoutDto request) {
        seatLayoutService.updateSeatLayout(id, request);

        return WebResponseDto.<String>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

}
