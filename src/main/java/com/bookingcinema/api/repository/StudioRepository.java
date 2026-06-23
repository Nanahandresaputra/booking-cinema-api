package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.StudioEntity;

public interface StudioRepository extends JpaRepository<StudioEntity, String> {
    
}
