package com.bookingcinema.api.services;

import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestBookedSeatDto;
import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.BookedSeatRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.SeatLayoutRepository;

@Service
public class BookedSeatServiceBulk {

        private final SeatLayoutRepository seatLayoutRepository;
        private final BookedSeatRepository bookedSeatRepository;
        private final MovieScheduleRepository movieScheduleRepository;

        public BookedSeatServiceBulk(SeatLayoutRepository seatLayoutRepository,
                        BookedSeatRepository bookedSeatRepository,
                        MovieScheduleRepository movieScheduleRepository) {
                this.seatLayoutRepository = seatLayoutRepository;
                this.bookedSeatRepository = bookedSeatRepository;
                this.movieScheduleRepository = movieScheduleRepository;
        }

        @Transactional
        public void createBulkBookedSeat(List<RequestBookedSeatDto> requests) {

                List<BookedSeatEntity> bookedSeatEntities = requests.stream().map(request -> BookedSeatEntity.builder()
                                .seatLayout(seatLayoutRepository.findById(request.getSeatLayoutId())
                                                .orElseThrow(ResourceNotFoundException::new))
                                .movieSchedule(movieScheduleRepository.findById(request.getMoviesSchedulesId())
                                                .orElseThrow(ResourceNotFoundException::new))
                                .status(request.getStatus())
                                .build()).toList();

                bookedSeatRepository.saveAll(bookedSeatEntities);
        }

        @Transactional
        public void updateBulkStatusBookedSeat(MovieSchedulesEntity movieSchedulesEntity, String status) {

                if (ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE.getValue().equals(status)) {
                        OffsetDateTime cutOff = Instant.now().minus(Duration.ofMinutes(5)).atOffset(ZoneOffset.UTC);

                        List<BookedSeatEntity> expiredSeats = bookedSeatRepository
                                        .findExpiredSeatsForUpdate(movieSchedulesEntity.getId(), cutOff);

                        if (!expiredSeats.isEmpty()) {
                                expiredSeats.forEach(seat -> seat.setStatus(status));
                                bookedSeatRepository.saveAll(expiredSeats);
                        }
                } else {
                        List<BookedSeatEntity> seats = bookedSeatRepository
                                        .findByMovieScheduleIdForBulkUpdate(movieSchedulesEntity.getId());

                        if (!seats.isEmpty()) {
                                seats.forEach(seat -> seat.setStatus(status));
                                bookedSeatRepository.saveAll(seats);
                        }
                }
        }
}
