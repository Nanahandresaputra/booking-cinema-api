package com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class XenditMetaDataInfo {

    private String movieScheduleId;

    private String cinema;

    private String studio;

    private String movie;

    private String schedule;

    @JsonProperty("ticket_breakdown")
    private List<XenditMetaTicketBreakdown> ticketBreakdown;

}
