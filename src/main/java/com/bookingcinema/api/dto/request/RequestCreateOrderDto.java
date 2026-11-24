package com.bookingcinema.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RequestCreateOrderDto {
    @NotNull
    @NotBlank
    private String paymentMethodId;
}
