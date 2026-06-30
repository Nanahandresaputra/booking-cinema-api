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
public class RequestCinemaDto {
    @NotNull(groups = OnCreate.class)
    @NotEmpty(groups = OnCreate.class)
    private String name;
    
    private String address;

    private String longitude;
    
    private String latitude;  
    
    private Boolean isActive;
}
