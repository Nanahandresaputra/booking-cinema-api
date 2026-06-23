package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.MoviesEntity;

public interface MovieRepository extends JpaRepository<MoviesEntity, String> {
    
}
