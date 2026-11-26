package com.bookingcinema.api.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor 
public class RequestProcessOrderDto {
    @NotEmpty
    @NotNull
    private List<String> bookedSeatId;
}
