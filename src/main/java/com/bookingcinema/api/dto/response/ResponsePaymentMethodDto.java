package com.bookingcinema.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponsePaymentMethodDto {
    private String id;
    private String code;
    private String name;
    private Boolean isActive;
}
