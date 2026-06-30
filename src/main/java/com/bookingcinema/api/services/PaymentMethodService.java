package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestPaymentMethodDto;
import com.bookingcinema.api.dto.response.ResponsePaymentMethodDto;
import com.bookingcinema.api.entity.PaymentMethodEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.PaymentMethodRepository;

@Service
public class PaymentMethodService {

    private final PaymentMethodRepository paymentMethodRepository;

    public PaymentMethodService(PaymentMethodRepository paymentMethodRepository) {
        this.paymentMethodRepository = paymentMethodRepository;
    }

    public List<ResponsePaymentMethodDto> getAllPaymentMethods(Pageable pageable) {
        Page<PaymentMethodEntity> paymentMethodDatas = paymentMethodRepository.findAll(pageable);

        return paymentMethodDatas.stream().map((payment) -> ResponsePaymentMethodDto.builder()
                .id(payment.getId())
                .code(payment.getCode())
                .name(payment.getName())
                .isActive(payment.getIsActive())
                .build()).collect(Collectors.toList());
    }

    @Transactional
    public String cratePaymentMethod(RequestPaymentMethodDto request) {
        PaymentMethodEntity paymentMethod = new PaymentMethodEntity();

        paymentMethod.setCode(request.getCode());
        paymentMethod.setName(request.getName());
        paymentMethod.setIsActive(request.getIsActive());

        paymentMethodRepository.save(paymentMethod);

        return "Success";
    }

    @Transactional
    public String updatePaymentMethod(String id, RequestPaymentMethodDto request) {
        PaymentMethodEntity paymentMethod = paymentMethodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException());

        if (request.getCode() != null) {
            paymentMethod.setCode(request.getCode());
        }

        if (request.getName() != null) {
            paymentMethod.setName(request.getName());
        }

        
        if(request.getIsActive() != null){
            paymentMethod.setIsActive(request.getIsActive());
        }

        paymentMethodRepository.save(paymentMethod);

        return "Success";
    }

}
