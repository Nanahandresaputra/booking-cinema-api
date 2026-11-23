package com.bookingcinema.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.entity.MoviesEntity;

public interface MovieScheduleRepository extends JpaRepository<MovieSchedulesEntity, String> {
    List<MovieSchedulesEntity> findAllByMovie(MoviesEntity movie);

}
