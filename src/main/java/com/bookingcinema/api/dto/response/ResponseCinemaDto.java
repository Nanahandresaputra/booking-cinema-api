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
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseCinemaDto {
    private String id;
    private String name;
    private String address;
    private List<ResponseStudioDto> studios;
    private String latitude;
    private String longitude;
    private Boolean isActive;

}
