package com.bookingcinema.api.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestMovieScheduleDto {
    @NotNull(groups = OnCreate.class)
    private LocalTime timeSchedule;

    @NotNull(groups = OnCreate.class)
    private LocalDate dateSchedule;

    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String movieId;

    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String studioId;

    @NotNull(groups = OnCreate.class)
    private Integer price;

    @NotNull(groups = OnCreate.class)
    private String status;
}
