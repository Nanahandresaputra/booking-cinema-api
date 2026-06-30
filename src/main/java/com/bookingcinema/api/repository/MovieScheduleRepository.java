package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.MovieSchedulesEntity;

public interface MovieScheduleRepository extends JpaRepository<MovieSchedulesEntity, String> {
    
}
