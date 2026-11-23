package com.bookingcinema.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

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

        public BookedSeatService(BookedSeatRepository bookedSeatRepository,
                        MovieScheduleRepository movieScheduleRepository,
                        SeatLayoutRepository seatLayoutRepository) {
                this.bookedSeatRepository = bookedSeatRepository;
                this.movieScheduleRepository = movieScheduleRepository;
                this.seatLayoutRepository = seatLayoutRepository;
        }

        public List<ResponseBookedSeatDto> getBookedSeats(String movieScheduleId) {
                MovieSchedulesEntity movieScheduleData = movieScheduleRepository.findById(movieScheduleId)
                                .orElseThrow(ResourceNotFoundException::new);

                List<BookedSeatEntity> bookedSeatData = bookedSeatRepository.findAllByMovieSchedule(movieScheduleData);

                return bookedSeatData.stream().map(bookedSeat -> ResponseBookedSeatDto.builder()
                                .id(bookedSeat.getId())
                                .numberSeat(bookedSeat.getSeatLayout().getNumberSeat())
                                .rowIndex(bookedSeat.getSeatLayout().getRowIndex())
                                .status(bookedSeat.getStatus())
                                .build()).toList();
        }

        public String createBulkBookedSeat(List<RequestBookedSeatDto> requests) {

                List<BookedSeatEntity> bookedSeatEntities = requests.stream().map(request -> BookedSeatEntity.builder()
                                .seatLayout(seatLayoutRepository.findById(request.getSeatLayoutId())
                                                .orElseThrow(ResourceNotFoundException::new))
                                .movieSchedule(movieScheduleRepository.findById(request.getMoviesSchedulesId())
                                                .orElseThrow(ResourceNotFoundException::new))
                                .status(request.getStatus())
                                .build()).toList();

                bookedSeatRepository.saveAll(bookedSeatEntities);

                return "Success";
        }

        public String updateStatusBookedSeat(String id, String status) {

                BookedSeatEntity bookedSeatData = bookedSeatRepository.findByIdForUpdate(id)
                                .orElseThrow(ResourceNotFoundException::new);

                if (((status != null) && ConstantValue.validateBookedSeatStatus(status)) || bookedSeatData.getStatus()
                                .equals(ConstantValue.BOOKED_SEAT_STATUS.BOOKED.getValue())) {
                        bookedSeatData.setStatus(status);
                } else {
                        throw new InvalidStatusException();
                }

                return "Success";
        }
}
