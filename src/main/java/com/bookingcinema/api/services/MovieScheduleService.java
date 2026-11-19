package com.bookingcinema.api.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseAgeRatingDto;
import com.bookingcinema.api.dto.response.ResponseCinemaDto;
import com.bookingcinema.api.dto.response.ResponseMovieDto;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseStudioDto;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleType.DetailMovieSchedule;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleType.PlaceMovieSchedule;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.entity.MoviesEntity;
import com.bookingcinema.api.entity.StudioEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.MovieRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.StudioRepository;

@Service
public class MovieScheduleService {

    private final MovieScheduleRepository movieScheduleRepository;
    private final MovieRepository movieRepository;
    private final StudioRepository studioRepository;

    public MovieScheduleService(MovieScheduleRepository movieScheduleRepository, MovieRepository movieRepository,
            StudioRepository studioRepository) {
        this.movieScheduleRepository = movieScheduleRepository;
        this.movieRepository = movieRepository;
        this.studioRepository = studioRepository;
    }

    public ResponseMovieScheduleDto getMovieSchedulesListPortal(String id) {
        // Page<MovieSchedulesEntity> scheduleData =
        // movieScheduleRepository.findAll(pageable);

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

        // return scheduleData.stream().map(movieSchedule ->
        // ResponseMovieScheduleDto.builder()
        // .id(movieSchedule.getId())
        // .timeSchedule(movieSchedule.getTimeSchedule())
        // .dateSchedule(movieSchedule.getDateSchedule())
        // .movie(ResponseMovieDto.builder()
        // .id(movieSchedule.getMovie().getId())
        // .name(movieSchedule.getMovie().getName())
        // .posterImg(movieSchedule.getMovie().getPosterImg())
        // .build())
        // .cinema(ResponseCinemaDto.builder()
        // .id(movieSchedule.getStudio().getCinema().getId())
        // .name(movieSchedule.getStudio().getCinema().getName())
        // .build())
        // .studio(ResponseStudioDto.builder()
        // .id(movieSchedule.getStudio().getId())
        // .type(movieSchedule.getStudio().getType())
        // .build())
        // .price(movieSchedule.getPrice())
        // .build()).toList();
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

        movieScheduleRepository.save(movieSchedule);

        return "Success";
    }

    @Transactional
    public String updateMovieSchedule(String id, RequestMovieScheduleDto request) {

        MovieSchedulesEntity movieSchedule = movieScheduleRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);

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

        if (request.getPrice() > 0) {
            movieSchedule.setPrice(request.getPrice());
        }

        movieScheduleRepository.save(movieSchedule);

        return "Success";
    }
}
