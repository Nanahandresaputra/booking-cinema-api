package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.dto.request.RequestMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseCinemaDto;
import com.bookingcinema.api.dto.response.ResponseMovieDto;
import com.bookingcinema.api.dto.response.ResponseMovieScheduleDto;
import com.bookingcinema.api.dto.response.ResponseStudioDto;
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

    public List<ResponseMovieScheduleDto> getMovieSchedulesListPortal(Pageable pageable) {
        Page<MovieSchedulesEntity> scheduleData = movieScheduleRepository.findAll(pageable);

        return scheduleData.stream().map((movieSchedule) -> ResponseMovieScheduleDto.builder()
                .id(movieSchedule.getId())
                .timeSchedule(movieSchedule.getTimeSchedule())
                .dateSchedule(movieSchedule.getDateSchedule())
                .movie(ResponseMovieDto.builder()
                        .id(movieSchedule.getMovie().getId())
                        .name(movieSchedule.getMovie().getName())
                        .posterImg(movieSchedule.getMovie().getPosterImg())
                        .build())
                .cinema(ResponseCinemaDto.builder()
                        .id(movieSchedule.getStudio().getCinema().getId())
                        .name(movieSchedule.getStudio().getCinema().getName())
                        .build())
                .studio(ResponseStudioDto.builder()
                        .id(movieSchedule.getStudio().getId())
                        .type(movieSchedule.getStudio().getType())
                        .build())
                .price(movieSchedule.getPrice())
                .build()).collect(Collectors.toList());
    }

    @Transactional
    public String createMovieSchedule(RequestMovieScheduleDto request) {

        MovieSchedulesEntity movieSchedule = new MovieSchedulesEntity();

        MoviesEntity movieData = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException());

        StudioEntity studioData = studioRepository.findById(request.getStudioId())
                .orElseThrow(() -> new ResourceNotFoundException());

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
                .orElseThrow(() -> new ResourceNotFoundException());

        if (request.getTimeSchedule() != null) {
            movieSchedule.setTimeSchedule(request.getTimeSchedule());
        }

        if (request.getDateSchedule() != null) {
            movieSchedule.setDateSchedule(request.getDateSchedule());
        }

        if (request.getMovieId() != null) {
            MoviesEntity movieData = movieRepository.findById(request.getMovieId())
                    .orElseThrow(() -> new ResourceNotFoundException());

            movieSchedule.setMovie(movieData);
        }

        if (request.getStudioId() != null) {
            StudioEntity studioData = studioRepository.findById(request.getStudioId())
                    .orElseThrow(() -> new ResourceNotFoundException());

            movieSchedule.setStudio(studioData);
        }

        if (request.getPrice() > 0) {
            movieSchedule.setPrice(request.getPrice());
        }

        movieScheduleRepository.save(movieSchedule);

        return "Success";
    }
}
