package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.CategoriesEntity;

public interface CategoryRepository extends JpaRepository<CategoriesEntity, String> {
    
}
