package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.AgeRatingsEntity;

public interface AgeRatingRepository extends JpaRepository<AgeRatingsEntity, String> {
    
}
