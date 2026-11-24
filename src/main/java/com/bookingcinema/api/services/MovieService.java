package com.bookingcinema.api.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.request.RequestMovieDto;
import com.bookingcinema.api.dto.response.ResponseAgeRatingDto;
import com.bookingcinema.api.dto.response.ResponseCategoryDto;
import com.bookingcinema.api.dto.response.ResponseMovieDto;
import com.bookingcinema.api.entity.AgeRatingsEntity;
import com.bookingcinema.api.entity.CategoriesEntity;
import com.bookingcinema.api.entity.MovieCategoryPivotEntity;
import com.bookingcinema.api.entity.MoviesEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.AgeRatingRepository;
import com.bookingcinema.api.repository.CategoryRepository;
import com.bookingcinema.api.repository.MovieCategoryPivotRepository;
import com.bookingcinema.api.repository.MovieRepository;
import com.bookingcinema.api.utils.R2StorageTools;

@Service
public class MovieService {

        private final MovieRepository movieRepository;

        private final AgeRatingRepository ageRatingRepository;

        private final CategoryRepository categoryRepository;

        private final MovieCategoryPivotRepository movieCategoryPivotRepository;

        private final R2StorageTools r2StorageTools;

        public MovieService(MovieRepository movieRepository, AgeRatingRepository ageRatingRepository,
                        CategoryRepository categoryRepository,
                        MovieCategoryPivotRepository movieCategoryPivotRepository,
                        R2StorageTools r2StorageTools) {
                this.movieRepository = movieRepository;
                this.ageRatingRepository = ageRatingRepository;
                this.categoryRepository = categoryRepository;
                this.movieCategoryPivotRepository = movieCategoryPivotRepository;
                this.r2StorageTools = r2StorageTools;
        }

        public List<ResponseMovieDto> getMovies(Pageable pageable) {

                Page<MoviesEntity> movieDatas = movieRepository.findAll(pageable);

                return movieDatas.stream().map(movie -> ResponseMovieDto.builder()
                                .id(movie.getId())
                                .name(movie.getName())
                                .ageRating(ResponseAgeRatingDto.builder()
                                                .id(movie.getAgeRating().getId())
                                                .name(movie.getAgeRating().getName())
                                                .code(movie.getAgeRating().getCode())
                                                .logoImg(movie.getAgeRating().getLogoImg())
                                                .build())
                                .movieRating(movie.getMovieRating())
                                .posterImg(movie.getPosterImg())
                                .isActive(movie.getIsActive())
                                .build()).toList();
        }

        public ResponseMovieDto getMovieDetail(String id) {

                MoviesEntity movieData = movieRepository.findById(id)
                                .orElseThrow(ResourceNotFoundException::new);

                return ResponseMovieDto.builder()
                                .id(movieData.getId())
                                .name(movieData.getName())
                                .synopsis(movieData.getSynopsis())
                                .categories(movieData.getCategories().stream()
                                                .map(category -> ResponseCategoryDto.builder()
                                                                .id(category.getCategory().getId())
                                                                .name(category.getCategory().getName()).build())
                                                .toList())
                                .ageRating(ResponseAgeRatingDto.builder()
                                                .id(movieData.getAgeRating().getId())
                                                .name(movieData.getAgeRating().getName())
                                                .code(movieData.getAgeRating().getCode())
                                                .logoImg(movieData.getAgeRating().getLogoImg())
                                                .build())
                                .movieRating(movieData.getMovieRating())
                                .posterImg(movieData.getPosterImg())
                                .bannerImg(movieData.getBannerImg())
                                .trailterUrl(movieData.getTrailerUrl())
                                .duration(movieData.getDuration())
                                .producer(movieData.getProducer())
                                .castMember(movieData.getCastMember())
                                .writer(movieData.getWriter())
                                .build();
        }

        @Transactional
        public void createMovie(RequestMovieDto request) {

                AgeRatingsEntity ageRating = ageRatingRepository.findById(request.getAgeRatingId())
                                .orElseThrow(ResourceNotFoundException::new);

                List<CategoriesEntity> categories = request.getCategoriesId().stream().map(categoryId -> {
                        return categoryRepository.findById(categoryId)
                                        .orElseThrow(ResourceNotFoundException::new);
                }).toList();

                MoviesEntity movie = new MoviesEntity();

                String posterUrl = r2StorageTools.uploadImageToR2(request.getPosterImg(),
                                ConstantValue.MOVIE_FOLDER_LABEL,
                                "poster" + request.getName(),
                                ConstantValue.ALLOWED_TYPES_IMAGE);

                String bannerUrl = r2StorageTools.uploadImageToR2(request.getBannerImg(),
                                ConstantValue.MOVIE_FOLDER_LABEL,
                                "banner" + request.getName(),
                                ConstantValue.ALLOWED_TYPES_IMAGE);

                movie.setName(request.getName());
                movie.setSynopsis(request.getSynopsis());
                movie.setAgeRating(ageRating);
                movie.setMovieRating(request.getMovieRating());
                movie.setPosterImg(posterUrl);
                movie.setBannerImg(bannerUrl);
                movie.setTrailerUrl(request.getTrailerUrl());
                movie.setDuration(request.getDuration());
                movie.setProducer(request.getProducer());
                movie.setCastMember(request.getCastMember());
                movie.setWriter(request.getWriter());
                movie.setIsActive(request.getIsActive());

                List<MovieCategoryPivotEntity> setMovieCategoryData = categories.stream().map(category -> {

                        MovieCategoryPivotEntity movieCategoryPivot = new MovieCategoryPivotEntity();

                        movieCategoryPivot.setId(null);
                        movieCategoryPivot.setMovie(movie);
                        movieCategoryPivot.setCategory(category);

                        return movieCategoryPivot;
                }).toList();

                movieCategoryPivotRepository.saveAll(setMovieCategoryData);
        }

        @Transactional
        public void updateMovie(String id, RequestMovieDto request) {

                MoviesEntity movie = movieRepository.findById(id).orElseThrow(ResourceNotFoundException::new);

                String validateStr = request.getName() != null ? request.getName() : movie.getName();

                if (request.getAgeRatingId() != null) {
                        AgeRatingsEntity ageRating = ageRatingRepository.findById(request.getAgeRatingId())
                                        .orElseThrow(ResourceNotFoundException::new);

                        movie.setAgeRating(ageRating);
                }

                if (request.getCategoriesId() != null) {

                        List<String> currentCategoriesMovie = movie.getCategories().stream()
                                        .map(category -> category.getCategory().getId()).toList();

                        List<String> newCategories = request.getCategoriesId().stream()
                                        .filter(catId -> !currentCategoriesMovie.contains(catId))
                                        .toList();

                        List<String> notIncludedCurrent = currentCategoriesMovie.stream()
                                        .filter(catId -> !request.getCategoriesId().contains(catId))
                                        .toList();

                        // save new catetories movie
                        if (newCategories != null) {
                                List<CategoriesEntity> validCategoriesToSave = newCategories.stream()
                                                .map(categoryId -> {
                                                        return categoryRepository
                                                                        .findById(categoryId)
                                                                        .orElseThrow(ResourceNotFoundException::new);
                                                }).toList();

                                List<MovieCategoryPivotEntity> setSaveMovieCategoryData = validCategoriesToSave.stream()
                                                .map(category -> {

                                                        MovieCategoryPivotEntity movieCategoryPivot = new MovieCategoryPivotEntity();

                                                        movieCategoryPivot.setId(null);
                                                        movieCategoryPivot.setMovie(movie);
                                                        movieCategoryPivot.setCategory(category);

                                                        return movieCategoryPivot;
                                                }).toList();

                                movieCategoryPivotRepository.saveAll(setSaveMovieCategoryData);

                        }

                        // delete not includ category exiting
                        if (notIncludedCurrent != null) {

                                List<CategoriesEntity> validCategoriesToDelete = notIncludedCurrent.stream()
                                                .map(categoryId -> {
                                                        return categoryRepository
                                                                        .findById(categoryId)
                                                                        .orElseThrow(ResourceNotFoundException::new);
                                                }).toList();

                                List<MovieCategoryPivotEntity> movieCategoryPivotToDelete = movieCategoryPivotRepository
                                                .findAllByCategoryInAndMovie(validCategoriesToDelete, movie);

                                if (movieCategoryPivotToDelete != null) {
                                        movieCategoryPivotRepository.deleteAll(movieCategoryPivotToDelete);
                                }

                        }

                }

                if (request.getPosterImg() != null) {

                        String posterUrl = r2StorageTools.uploadImageToR2(request.getPosterImg(),
                                        ConstantValue.MOVIE_FOLDER_LABEL,
                                        "poster" + validateStr,
                                        ConstantValue.ALLOWED_TYPES_IMAGE);

                        r2StorageTools.deleteImageFromR2(movie.getPosterImg());

                        movie.setPosterImg(posterUrl);
                }

                if (request.getBannerImg() != null) {

                        String bannerUrl = r2StorageTools.uploadImageToR2(request.getBannerImg(),
                                        ConstantValue.MOVIE_FOLDER_LABEL,
                                        "banner" + validateStr,
                                        ConstantValue.ALLOWED_TYPES_IMAGE);

                        r2StorageTools.deleteImageFromR2(movie.getBannerImg());

                        movie.setBannerImg(bannerUrl);
                }

                if (request.getName() != null) {
                        movie.setName(request.getName());
                }

                if (request.getSynopsis() != null) {
                        movie.setSynopsis(request.getSynopsis());
                }

                if (request.getMovieRating() != null) {
                        movie.setMovieRating(request.getMovieRating());
                }

                if (request.getTrailerUrl() != null) {
                        movie.setTrailerUrl(request.getTrailerUrl());
                }

                if (request.getDuration() > 0) {
                        movie.setDuration(request.getDuration());
                }

                if (request.getProducer() != null) {
                        movie.setProducer(request.getProducer());
                }

                if (request.getCastMember() != null) {
                        movie.setCastMember(request.getCastMember());

                }

                if (request.getWriter() != null) {
                        movie.setWriter(request.getWriter());
                }

                if (request.getIsActive() != null) {
                        movie.setIsActive(request.getIsActive());
                }

        }

}
