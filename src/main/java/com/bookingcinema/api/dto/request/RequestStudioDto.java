package com.bookingcinema.api.dto.request;

import com.bookingcinema.api.dto.request.validation.OnCreate;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestStudioDto {

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String type;

    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String cinemaId;
}
