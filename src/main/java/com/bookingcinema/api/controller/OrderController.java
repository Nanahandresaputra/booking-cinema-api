package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.external.xendit.requestWebhookPaymentLink.RequestWebhookPaymentLinkDto;
import com.bookingcinema.api.dto.external.xendit.responseXenditCreateInvoice.ResponseXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.request.RequestProcessOrderDto;
import com.bookingcinema.api.services.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/webhook-xendit")
    public WebResponseDto<String> webHokkInvoice(@RequestBody RequestWebhookPaymentLinkDto request) {
        orderService.xenditWebHookPayout(request);

        return WebResponseDto.<String>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .build();
    }

    @PostMapping("/order/{movieScheduleId}")
    public WebResponseDto<ResponseXenditCreateInvoiceDto> toProcessOrder(
            @PathVariable String movieScheduleId, @RequestBody RequestProcessOrderDto request) {

        ResponseXenditCreateInvoiceDto respCreateInvoice = orderService.processOrder(movieScheduleId, request);

        return WebResponseDto.<ResponseXenditCreateInvoiceDto>builder()
                .respCode(HttpStatus.OK.value())
                .message(ConstantValue.SUCCESS_MESSAGE)
                .data(respCreateInvoice)
                .build();
    }

}
