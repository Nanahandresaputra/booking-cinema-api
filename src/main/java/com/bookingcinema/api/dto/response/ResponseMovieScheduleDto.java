package com.bookingcinema.api.dto.response;

import java.util.List;

import com.bookingcinema.api.dto.response.ResponseMovieScheduleType.DetailMovieSchedule;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseMovieScheduleDto {
    private ResponseMovieDto movie;
    private List<DetailMovieSchedule> movieSchedule;
}
