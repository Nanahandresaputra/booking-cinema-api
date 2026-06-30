package com.bookingcinema.api.dto.response;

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
public class ResponseMovieScheduleDto {
    private String id;
    private LocalTime timeSchedule;
    private LocalDate dateSchedule;
    private ResponseMovieDto movie;
    private ResponseCinemaDto cinema;
    private ResponseStudioDto studio;
    private int price;
}
