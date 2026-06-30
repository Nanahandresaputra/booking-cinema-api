package com.bookingcinema.api.dto.request;

import com.bookingcinema.api.dto.request.validation.OnCreate;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestPaymentMethodDto {
    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String code;

    @NotNull(groups = OnCreate.class)
    @NotBlank(groups = OnCreate.class)
    private String name;

    private Boolean isActive;
}
