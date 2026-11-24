package com.bookingcinema.api.utils;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

@Component
public class ValidateRangeTimeBookedSeat {

    public Long rangeMinute(String dateUpdateAt) {

        // --- get minute update at logic
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS Z");
        OffsetDateTime odt = OffsetDateTime.parse(dateUpdateAt, fmt);
        long updateAtMinute = odt.toEpochSecond() / 60;

        // --- current datetime
        long currentMinute = java.time.Instant.now().getEpochSecond() / 60;

        return currentMinute - updateAtMinute;
    }
}
