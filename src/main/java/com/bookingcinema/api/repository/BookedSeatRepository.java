package com.bookingcinema.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;

public interface BookedSeatRepository extends JpaRepository<BookedSeatEntity, String> {
    Optional<List<BookedSeatEntity>> findAllByMovieSchedule(MovieSchedulesEntity movieSchedulesEntity);
}
