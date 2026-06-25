package com.bookingcinema.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.CategoriesEntity;
import com.bookingcinema.api.entity.MovieCategoryPivotEntity;
import com.bookingcinema.api.entity.MoviesEntity;

public interface MovieCategoryPivotRepository extends JpaRepository<MovieCategoryPivotEntity, String> {
    
    Optional<List<MovieCategoryPivotEntity>> findByMovieId(String movie);

    Optional<List<MovieCategoryPivotEntity>> findByCategoryId(String category);

    List<MovieCategoryPivotEntity> findAllByCategoryInAndMovie(List<CategoriesEntity> category, MoviesEntity movie);

}
