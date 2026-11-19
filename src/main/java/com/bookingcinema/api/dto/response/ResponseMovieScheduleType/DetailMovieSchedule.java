package com.bookingcinema.api.dto.response.ResponseMovieScheduleType;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailMovieSchedule {
    private String id;  // <- movie schedule id
    private LocalTime timeSchedule;
    private LocalDate dateSchedule;
    private String studioId;
    private String studio;
    private String cinema;
    private Integer price;
}
