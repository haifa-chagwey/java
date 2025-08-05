package com.haifachagwey;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class WorkingWithZoneId {
    public static void main(String[] args) {

        for(String zone : ZoneId.getAvailableZoneIds()) {
            System.out.println(zone);
        }

        System.out.println(LocalDateTime.now(ZoneId.of("Australia/Sydney")));

        System.out.println(ZonedDateTime.now());

        System.out.println(LocalDateTime.now());

        System.out.println(Instant.now());
    }
}
