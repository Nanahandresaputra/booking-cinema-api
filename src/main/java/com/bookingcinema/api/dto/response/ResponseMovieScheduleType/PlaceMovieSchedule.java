package com.bookingcinema.api.dto.response.ResponseMovieScheduleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaceMovieSchedule {
    private  String id; // <- studio id
    private String cinema;
    private String studio;
    private Integer price;
}
