package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, String> {
}
 