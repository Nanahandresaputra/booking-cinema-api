package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class XenditMetaTicketBreakdown {
    @JsonProperty("booked_seat_id")
    private String bookedSeatId;

    @JsonProperty("number_seat")
    private String numberSeat;
}
