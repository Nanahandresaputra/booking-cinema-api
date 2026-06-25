package com.bookingcinema.api.dto.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestMovieDto {

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String name;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String synopsis;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String ageRatingId;

    @NotNull(groups = OnCreate.class)
    private Double movieRating;

    @NotNull(groups = OnCreate.class)
    private MultipartFile posterImg;

    @NotNull(groups = OnCreate.class)
    private MultipartFile bannerImg;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String trailerUrl;

    @NotNull(groups = OnCreate.class)
    private int duration;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String producer;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String castMember;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String writer;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private List<String> categoriesId;

}
