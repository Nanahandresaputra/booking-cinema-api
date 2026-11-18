package com.bookingcinema.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.SeatLayoutEntity;
import com.bookingcinema.api.entity.StudioEntity;

public interface SeatLayoutRepository extends JpaRepository<SeatLayoutEntity, String> {
    List<SeatLayoutEntity> findByStudio(StudioEntity studio);
}
