package com.bookingcinema.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.FeePlatformEntity;

public interface FeePlatformRepository extends JpaRepository<FeePlatformEntity, String> {
    List<FeePlatformEntity> findAllByIsActive(Boolean isActive);
}
