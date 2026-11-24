package com.bookingcinema.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.common.WebResponseDto;
import com.bookingcinema.api.dto.request.RequestPaymentMethodDto;
import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.bookingcinema.api.dto.response.ResponsePaymentMethodDto;
import com.bookingcinema.api.repository.PaymentMethodRepository;
import com.bookingcinema.api.services.PaymentMethodService;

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
@RequestMapping("/payment-method")
public class PaymentMethodController {

        private final PaymentMethodService paymentMethodService;
        private final PaymentMethodRepository paymentMethodRepository;

        public PaymentMethodController(PaymentMethodService paymentMethodService,
                        PaymentMethodRepository paymentMethodRepository) {
                this.paymentMethodService = paymentMethodService;
                this.paymentMethodRepository = paymentMethodRepository;
        }

        @GetMapping
        public WebResponseDto<List<ResponsePaymentMethodDto>> getPaymentMethods(
                        @RequestParam(required = false, defaultValue = "1") int pageNo,
                        @RequestParam(required = false, defaultValue = "10") int pageSize) {

                List<ResponsePaymentMethodDto> paymentMethodData = paymentMethodService
                                .getAllPaymentMethods(PageRequest.of(pageNo - 1, pageSize));

                return WebResponseDto.<List<ResponsePaymentMethodDto>>builder()
                                .respCode(HttpStatus.OK.value())
                                .message(ConstantValue.SUCCESS_MESSAGE)
                                .pageNo(pageNo)
                                .pageSize(pageSize)
                                .total(paymentMethodRepository.count())
                                .data(paymentMethodData)
                                .build();
        }

        @PostMapping
        public WebResponseDto<String> createPaymentMethod(
                        @RequestBody @Validated(OnCreate.class) RequestPaymentMethodDto request) {

                paymentMethodService.cratePaymentMethod(request);

                return WebResponseDto.<String>builder()
                                .respCode(HttpStatus.OK.value())
                                .message(ConstantValue.SUCCESS_MESSAGE)
                                .build();
        }

        @PatchMapping("/{id}")
        public WebResponseDto<String> updatePaymentMethod(
                        @PathVariable String id,
                        @RequestBody RequestPaymentMethodDto request) {

                paymentMethodService.updatePaymentMethod(id, request);

                return WebResponseDto.<String>builder()
                                .respCode(HttpStatus.OK.value())
                                .message(ConstantValue.SUCCESS_MESSAGE)
                                .build();
        }

}
