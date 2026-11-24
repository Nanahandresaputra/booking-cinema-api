package com.bookingcinema.api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestCreateOrderDto;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.MovieScheduleRepository;

@Service
public class OrderService {
    private final BookedSeatServiceBulk bookedSeatServiceBulk;
    private final MovieScheduleRepository movieScheduleRepository;

    public OrderService(BookedSeatServiceBulk bookedSeatServiceBulk,
            MovieScheduleRepository movieScheduleRepository) {
        this.bookedSeatServiceBulk = bookedSeatServiceBulk;
        this.movieScheduleRepository = movieScheduleRepository;
    }

    @Transactional
    public void onProcessOrder(String movieScheduleId, RequestCreateOrderDto request) {

        MovieSchedulesEntity movieScheduleData = movieScheduleRepository.findById(movieScheduleId)
                .orElseThrow(ResourceNotFoundException::new);

        bookedSeatServiceBulk.updateBulkStatusBookedSeat(movieScheduleData,
                ConstantValue.BOOKED_SEAT_STATUS.ONSELECT.getValue());

    }
}
