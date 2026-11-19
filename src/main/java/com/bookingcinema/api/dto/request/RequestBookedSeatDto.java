package com.bookingcinema.api.dto.request;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestBookedSeatDto {
    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String seatLayoutId;

    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String status;

    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String moviesSchedulesId;
}
