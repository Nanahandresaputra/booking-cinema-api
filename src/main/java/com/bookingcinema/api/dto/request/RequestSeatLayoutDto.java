package com.bookingcinema.api.dto.request;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestSeatLayoutDto {

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String numberSeat;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private Integer rowIndex;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String display;

    private String studioId;
}
