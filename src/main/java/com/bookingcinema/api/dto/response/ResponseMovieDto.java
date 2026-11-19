package com.bookingcinema.api.dto.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class ResponseMovieDto {
    private String id;
    private String name;
    private String synopsis;
    private List<ResponseCategoryDto> categories;
    private ResponseAgeRatingDto ageRating;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private double movieRating;
    private String posterImg;
    private String bannerImg;
    private String trailterUrl;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private Integer duration;
    private String producer;
    private String castMember;
    private String writer;
    private Boolean isActive;

}
