package com.bookingcinema.api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.response.ResponseBookedSeatDto;
import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.exception.InvalidStatusException;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.BookedSeatRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;

@Service
public class BookedSeatService {
        private final BookedSeatRepository bookedSeatRepository;
        private final MovieScheduleRepository movieScheduleRepository;
        private final BookedSeatServiceBulk bookedSeatServiceBulk;

        public BookedSeatService(BookedSeatRepository bookedSeatRepository,
                        MovieScheduleRepository movieScheduleRepository,
                        BookedSeatServiceBulk bookedSeatServiceBulk) {
                this.bookedSeatRepository = bookedSeatRepository;
                this.movieScheduleRepository = movieScheduleRepository;
                this.bookedSeatServiceBulk = bookedSeatServiceBulk;
        }

        public List<ResponseBookedSeatDto> getBookedSeats(String movieScheduleId) {
                MovieSchedulesEntity movieScheduleData = movieScheduleRepository.findById(movieScheduleId)
                                .orElseThrow(ResourceNotFoundException::new);

                bookedSeatServiceBulk.updateBulkStatusBookedSeat(movieScheduleData,
                                ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE.getValue(), Optional.empty());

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
