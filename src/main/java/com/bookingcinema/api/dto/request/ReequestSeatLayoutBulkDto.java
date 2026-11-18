package com.bookingcinema.api.dto.request;

import java.util.List;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReequestSeatLayoutBulkDto {
    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String studioId;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private List<RequestSeatLayoutDto> seats;
}
