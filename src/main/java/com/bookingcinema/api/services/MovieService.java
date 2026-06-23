package com.bookingcinema.api.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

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
import com.bookingcinema.api.utils.UtilityTools;

@Service
public class MovieService {

        private final MovieRepository movieRepository;

        private final AgeRatingRepository ageRatingRepository;

        private final CategoryRepository categoryRepository;;

        private final MovieCategoryPivotRepository movieCategoryPivotRepository;

        private final UtilityTools utilityTools;

        public MovieService(MovieRepository movieRepository, AgeRatingRepository ageRatingRepository,
                        CategoryRepository categoryRepository,
                        MovieCategoryPivotRepository movieCategoryPivotRepository,
                        UtilityTools utilityTools) {
                this.movieRepository = movieRepository;
                this.ageRatingRepository = ageRatingRepository;
                this.categoryRepository = categoryRepository;
                this.movieCategoryPivotRepository = movieCategoryPivotRepository;
                this.utilityTools = utilityTools;
        }

        public List<ResponseMovieDto> getMovies(Pageable pageable) {

                Page<MoviesEntity> movieDatas = movieRepository.findAll(pageable);

                return movieDatas.stream().map((movie) -> ResponseMovieDto.builder()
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
                                .build()).collect(Collectors.toList());
        }

        public ResponseMovieDto getMovieDetail(String id) {

                MoviesEntity movieData = movieRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException());

                return ResponseMovieDto.builder()
                                .id(movieData.getId())
                                .name(movieData.getName())
                                .synopsis(movieData.getSynopsis())
                                .categories(movieData.getCategories().stream()
                                                .map((category) -> ResponseCategoryDto.builder()
                                                                .id(category.getCategory().getId())
                                                                .name(category.getCategory().getName()).build())
                                                .collect(Collectors.toList()))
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
        public String createMovie(RequestMovieDto request) {

                AgeRatingsEntity ageRating = ageRatingRepository.findById(request.getAgeRatingId())
                                .orElseThrow(() -> new ResourceNotFoundException());

                List<CategoriesEntity> categories = request.getCategoriesId().stream().map((categoryId) -> {
                        CategoriesEntity categoryData = categoryRepository.findById(categoryId)
                                        .orElseThrow(() -> new ResourceNotFoundException());
                        return categoryData;
                }).collect(Collectors.toList());

                MoviesEntity movie = new MoviesEntity();

                String posterUrl = utilityTools.uploadImageToR2(request.getPosterImg(), "movies",
                                "poster" + request.getName(),
                                ConstantValue.ALLOWED_TYPES_IMAGE);

                String bannerUrl = utilityTools.uploadImageToR2(request.getBannerImg(), "movies",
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

                List<MovieCategoryPivotEntity> setMovieCategoryData = categories.stream().map((category) -> {

                        MovieCategoryPivotEntity movieCategoryPivot = new MovieCategoryPivotEntity();

                        movieCategoryPivot.setId(null);
                        movieCategoryPivot.setMovie(movie);
                        movieCategoryPivot.setCategory(category);

                        return movieCategoryPivot;
                }).collect(Collectors.toList());

                movieCategoryPivotRepository.saveAll(setMovieCategoryData);

                return "Success";
        }

}
