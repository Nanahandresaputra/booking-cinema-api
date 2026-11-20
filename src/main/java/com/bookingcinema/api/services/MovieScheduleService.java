package com.bookingcinema.api.services;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestBookedSeatDto;
import com.bookingcinema.api.dto.request.RequestMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseAgeRatingDto;
import com.bookingcinema.api.dto.response.ResponseMovieDto;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleType.DetailMovieSchedule;
import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.entity.MoviesEntity;
import com.bookingcinema.api.entity.SeatLayoutEntity;
import com.bookingcinema.api.entity.StudioEntity;
import com.bookingcinema.api.exception.InvalidStatusException;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.MovieRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.SeatLayoutRepository;
import com.bookingcinema.api.repository.StudioRepository;

@Service
public class MovieScheduleService {

        private final MovieScheduleRepository movieScheduleRepository;
        private final MovieRepository movieRepository;
        private final StudioRepository studioRepository;
        private final BookedSeatService bookedSeatService;
        private final SeatLayoutRepository seatLayoutRepository;

        public MovieScheduleService(MovieScheduleRepository movieScheduleRepository, MovieRepository movieRepository,
                        StudioRepository studioRepository, BookedSeatService bookedSeatService,
                        SeatLayoutRepository seatLayoutRepository) {
                this.movieScheduleRepository = movieScheduleRepository;
                this.movieRepository = movieRepository;
                this.studioRepository = studioRepository;
                this.bookedSeatService = bookedSeatService;
                this.seatLayoutRepository = seatLayoutRepository;
        }

        public ResponseMovieScheduleDto getMovieSchedulesListPortal(String id) {

                MoviesEntity movieData = movieRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
                List<MovieSchedulesEntity> movieSchedules = movieScheduleRepository.findAllByMovie(movieData)
                                .orElseThrow(ResourceNotFoundException::new);

                return ResponseMovieScheduleDto.builder()
                                .movie(ResponseMovieDto.builder()
                                                .id(movieData.getId())
                                                .name(movieData.getName())
                                                .ageRating(ResponseAgeRatingDto.builder()
                                                                .code(movieData.getAgeRating().getCode())
                                                                .name(movieData.getAgeRating().getName())
                                                                .logoImg(movieData.getAgeRating().getLogoImg())
                                                                .build())
                                                .synopsis(movieData.getSynopsis())
                                                .movieRating(movieData.getMovieRating())
                                                .duration(movieData.getDuration())
                                                .posterImg(movieData.getPosterImg())
                                                .bannerImg(movieData.getBannerImg())
                                                .trailterUrl(movieData.getTrailerUrl())
                                                .build())
                                .movieSchedule(movieSchedules.stream().map(schedule -> DetailMovieSchedule.builder()
                                                .id(schedule.getId())
                                                .dateSchedule(schedule.getDateSchedule())
                                                .timeSchedule(schedule.getTimeSchedule())
                                                .studioId(schedule.getStudio().getId())
                                                .studio(schedule.getStudio().getType())
                                                .cinema(schedule.getStudio().getCinema().getName())
                                                .price(schedule.getPrice())
                                                .build()).toList())
                                .build();
        }

        @Transactional
        public String createMovieSchedule(RequestMovieScheduleDto request) {

                MovieSchedulesEntity movieSchedule = new MovieSchedulesEntity();

                MoviesEntity movieData = movieRepository.findById(request.getMovieId())
                                .orElseThrow(ResourceNotFoundException::new);

                StudioEntity studioData = studioRepository.findById(request.getStudioId())
                                .orElseThrow(ResourceNotFoundException::new);

                movieSchedule.setTimeSchedule(request.getTimeSchedule());
                movieSchedule.setDateSchedule(request.getDateSchedule());
                movieSchedule.setMovie(movieData);
                movieSchedule.setStudio(studioData);
                movieSchedule.setPrice(request.getPrice());
                movieSchedule.setStatus(request.getStatus());

                if (!ConstantValue.validateMovieScheduleStatus(request.getStatus())) {
                        throw new InvalidStatusException();
                }

                MovieSchedulesEntity movieSchedulesEntity = movieScheduleRepository.save(movieSchedule);

                if (request.getStatus().equals(ConstantValue.MOVIE_SCHEDULE_STATUS.PUBLISHED.getValue())) {
                        List<SeatLayoutEntity> seatLayoutDataByStudioSchedule = seatLayoutRepository
                                        .findByStudio(studioData)
                                        .orElseThrow(ResourceNotFoundException::new);

                        List<RequestBookedSeatDto> requestBookedSeat = seatLayoutDataByStudioSchedule.stream()
                                        .map(seat -> RequestBookedSeatDto.builder()
                                                        .status(ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE
                                                                        .getValue())
                                                        .seatLayoutId(seat.getId())
                                                        .moviesSchedulesId(movieSchedulesEntity.getId())
                                                        .build())
                                        .toList();

                        bookedSeatService.createBulkBookedSeat(requestBookedSeat);
                }

                return "Success";
        }

        @Transactional
        public String updateMovieSchedule(String id, RequestMovieScheduleDto request) {

                MovieSchedulesEntity movieSchedule = movieScheduleRepository.findById(id)
                                .orElseThrow(ResourceNotFoundException::new);

                if (movieSchedule.getStatus().equals(ConstantValue.MOVIE_SCHEDULE_STATUS.PUBLISHED.getValue())
                                || movieSchedule.getStatus().equals(
                                                ConstantValue.MOVIE_SCHEDULE_STATUS.TAKEDOWN_OR_EXPIRED.getValue())) {
                        throw new InvalidStatusException(ConstantValue.ERROR_MESSAGE.INVALID_STATUS_DRAFT.getValue());
                }

                if (movieSchedule.getStatus().equals(ConstantValue.MOVIE_SCHEDULE_STATUS.DRAFT.getValue())) {
                        throw new InvalidStatusException(ConstantValue.ERROR_MESSAGE.INVALID_STATUS_DRAFT.getValue());
                }

                if (request.getTimeSchedule() != null) {
                        movieSchedule.setTimeSchedule(request.getTimeSchedule());
                }

                if (request.getDateSchedule() != null) {
                        movieSchedule.setDateSchedule(request.getDateSchedule());
                }

                if (request.getMovieId() != null) {
                        MoviesEntity movieData = movieRepository.findById(request.getMovieId())
                                        .orElseThrow(ResourceNotFoundException::new);

                        movieSchedule.setMovie(movieData);
                }

                if (request.getStudioId() != null) {
                        StudioEntity studioData = studioRepository.findById(request.getStudioId())
                                        .orElseThrow(ResourceNotFoundException::new);

                        movieSchedule.setStudio(studioData);
                }

                if (request.getPrice() != null) {
                        movieSchedule.setPrice(request.getPrice());
                }

                if (request.getStatus() != null) {
                        if (!ConstantValue.validateMovieScheduleStatus(request.getStatus())) {
                                throw new InvalidStatusException();
                        }
                        movieSchedule.setStatus(request.getStatus());
                }

                MovieSchedulesEntity movieSchedulesEntity = movieScheduleRepository.save(movieSchedule);

                if (request.getStatus().equals(ConstantValue.MOVIE_SCHEDULE_STATUS.PUBLISHED.getValue())) {
                        StudioEntity studioData = studioRepository
                                        .findById(request.getStudioId() != null ? request.getStudioId()
                                                        : movieSchedule.getStudio().getId())
                                        .orElseThrow(ResourceNotFoundException::new);

                        List<SeatLayoutEntity> seatLayoutDataByStudioSchedule = seatLayoutRepository
                                        .findByStudio(studioData)
                                        .orElseThrow(ResourceNotFoundException::new);

                        List<RequestBookedSeatDto> requestBookedSeat = seatLayoutDataByStudioSchedule.stream()
                                        .map(seat -> RequestBookedSeatDto.builder()
                                                        .status(ConstantValue.BOOKED_SEAT_STATUS.ONAVALILABLE
                                                                        .getValue())
                                                        .seatLayoutId(seat.getId())
                                                        .moviesSchedulesId(movieSchedulesEntity.getId())
                                                        .build())
                                        .toList();

                        bookedSeatService.createBulkBookedSeat(requestBookedSeat);
                }

                return "Success";
        }
}
