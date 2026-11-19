package com.bookingcinema.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder 
public class ResponseSeatLayoutDto {
    private String id;
    private String numberSeat;
    private Integer rowIndex;
    private String display;
}
