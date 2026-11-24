package com.bookingcinema.api.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.RequestXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.request.RequestCreateOrderDto;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.entity.PaymentMethodEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.PaymentMethodRepository;
import com.bookingcinema.api.utils.GenerateTxt;

@Service
public class OrderService {
    private final BookedSeatServiceBulk bookedSeatServiceBulk;
    private final MovieScheduleRepository movieScheduleRepository;
    private final PaymentMethodRepository paymentMethodRepository;
    private final XenditIntegrationService xenditIntegrationService;
    private final GenerateTxt generateTxt;

    public OrderService(BookedSeatServiceBulk bookedSeatServiceBulk, PaymentMethodRepository paymentMethodRepository,
            MovieScheduleRepository movieScheduleRepository, XenditIntegrationService xenditIntegrationService,
            GenerateTxt generateTxt) {
        this.bookedSeatServiceBulk = bookedSeatServiceBulk;
        this.movieScheduleRepository = movieScheduleRepository;
        this.paymentMethodRepository = paymentMethodRepository;
        this.xenditIntegrationService = xenditIntegrationService;
        this.generateTxt = generateTxt;
    }

    @Transactional
    public void onProcessOrder(String movieScheduleId, RequestCreateOrderDto request) {

        MovieSchedulesEntity movieScheduleData = movieScheduleRepository.findById(movieScheduleId)
                .orElseThrow(ResourceNotFoundException::new);

        bookedSeatServiceBulk.updateBulkStatusBookedSeat(movieScheduleData,
                ConstantValue.BOOKED_SEAT_STATUS.ONSELECT.getValue());
    }

    @Transactional
    public void paymentTicket() {
        List<String> paymentMethodDatas = paymentMethodRepository.findAllByStatus(true).stream()
                .map(payemtMethod -> payemtMethod.getCode()).toList();
        
        

        RequestXenditCreateInvoiceDto requestXenditCreateInvoiceDto = new RequestXenditCreateInvoiceDto();
        requestXenditCreateInvoiceDto.setExternalId(generateTxt.bookingCode());
        requestXenditCreateInvoiceDto.setPaymentMethods(paymentMethodDatas);

        // Integer xenditPaymentStatus = xenditIntegrationService.createInvoice(null);
    }

}
