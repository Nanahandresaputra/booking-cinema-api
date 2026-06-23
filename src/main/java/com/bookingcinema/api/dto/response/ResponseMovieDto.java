package com.bookingcinema.api.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseMovieDto {
    private String id;
    private String name;
    private String synopsis;
    private List<ResponseCategoryDto> categories;
    private ResponseAgeRatingDto ageRating;
    private double movieRating;
    private String posterImg;
    private String bannerImg;
    private String trailterUrl;
    private int duration;
    private String producer;
    private String castMember;
    private String writer;
}
