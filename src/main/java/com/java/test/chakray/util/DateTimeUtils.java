package com.java.test.chakray.util;

import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DateTimeUtils {

    private static final String MADAGASCAR_TIME_ZONE = "Indian/Antananarivo";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    
    public static ZonedDateTime parseToMadagascarZonedDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.isBlank()) return null;

        try {
            LocalDateTime localDateTime = LocalDateTime.parse(dateTimeStr, FORMATTER);
            return localDateTime.atZone(ZoneId.of(MADAGASCAR_TIME_ZONE));
        } catch (Exception e) {
            System.err.println("Error parsing date string: " + dateTimeStr + " -> " + e.getMessage());
            return null;
        }
    }

    public static ZonedDateTime getNowInMadagascarZonedDateTime() {
        return ZonedDateTime.now(ZoneId.of(MADAGASCAR_TIME_ZONE));
    }

    public static String getFormattedDate(ZonedDateTime zdt) {
        if (zdt == null) return null;
        return zdt.format(FORMATTER);
    }
}