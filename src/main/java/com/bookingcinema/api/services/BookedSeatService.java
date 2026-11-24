package com.bookingcinema.api.services;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestBookedSeatDto;
import com.bookingcinema.api.dto.response.ResponseBookedSeatDto;
import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.exception.InvalidStatusException;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.BookedSeatRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.SeatLayoutRepository;

@Service
public class BookedSeatService {
        private final BookedSeatRepository bookedSeatRepository;
        private final SeatLayoutRepository seatLayoutRepository;
        private final MovieScheduleRepository movieScheduleRepository;
        private final BookedSeatServiceBulk bookedSeatServiceBulk;

        public BookedSeatService(BookedSeatRepository bookedSeatRepository,
                        MovieScheduleRepository movieScheduleRepository,
                        SeatLayoutRepository seatLayoutRepository, BookedSeatServiceBulk bookedSeatServiceBulk) {
                this.bookedSeatRepository = bookedSeatRepository;
                this.movieScheduleRepository = movieScheduleRepository;
                this.seatLayoutRepository = seatLayoutRepository;
                this.bookedSeatServiceBulk = bookedSeatServiceBulk;
        }

        public List<ResponseBookedSeatDto> getBookedSeats(String movieScheduleId) {
                MovieSchedulesEntity movieScheduleData = movieScheduleRepository.findById(movieScheduleId)
                                .orElseThrow(ResourceNotFoundException::new);

                bookedSeatServiceBulk.updateBulkStatusBookedSeat(movieScheduleData,
                                ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE.getValue());

                List<BookedSeatEntity> bookedSeatData = bookedSeatRepository.findAllByMovieSchedule(movieScheduleData);

                return bookedSeatData.stream().map(bookedSeat -> ResponseBookedSeatDto.builder()
                                .id(bookedSeat.getId())
                                .numberSeat(bookedSeat.getSeatLayout().getNumberSeat())
                                .rowIndex(bookedSeat.getSeatLayout().getRowIndex())
                                .status(bookedSeat.getStatus())
                                .build()).toList();
        }

        @Transactional
        public void updateStatusBookedSeat(String id, String status) {

                BookedSeatEntity bookedSeatData = bookedSeatRepository.findByIdForUpdate(id)
                                .orElseThrow(ResourceNotFoundException::new);

                if (((status != null) && ConstantValue.validateBookedSeatStatus(status)) || bookedSeatData.getStatus()
                                .equals(ConstantValue.BOOKED_SEAT_STATUS.BOOKED.getValue())) {
                        bookedSeatData.setStatus(status);
                } else {
                        throw new InvalidStatusException();
                }
        }
}
