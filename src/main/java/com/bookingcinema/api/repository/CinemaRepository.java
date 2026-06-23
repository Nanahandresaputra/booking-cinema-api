package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.CinemasEntity;

public interface CinemaRepository extends JpaRepository<CinemasEntity, String> {
    
}
