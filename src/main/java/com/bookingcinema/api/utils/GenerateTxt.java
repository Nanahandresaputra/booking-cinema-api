package com.bookingcinema.api.utils;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class GenerateTxt {

    public static String generate() {
        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toUpperCase();
    }

    public String bookingCode() {
        String miliSecond = LocalDateTime.now(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("SSS"));
        String prefix = "SWX";
        return prefix + generate() + miliSecond;
    }

}
