package com.bookingcinema.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.MovieCategoryPivotEntity;

public interface MovieCategoryPivotRepository extends JpaRepository<MovieCategoryPivotEntity, String> {
    
    Optional<List<MovieCategoryPivotEntity>> findByMovieId(String movie);

    Optional<List<MovieCategoryPivotEntity>> findByCategoryId(String category);

}
