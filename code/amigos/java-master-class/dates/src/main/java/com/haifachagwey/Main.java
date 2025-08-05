package com.haifachagwey;

import java.time.*;

// Lesson 103
public class Main {
    public static void main(String[] args) {

        System.out.println("LocalDateTime");
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);
        System.out.println("Day of week = " + localDateTime.getDayOfWeek());
        System.out.println("Day of month = " + localDateTime.getDayOfMonth());
        System.out.println("Day of year = " + localDateTime.getDayOfYear());
        System.out.println("Year = " + localDateTime.getYear());
        System.out.println("Month = " + localDateTime.getMonth());
        System.out.println("Hour = " + localDateTime.getHour());
        System.out.println("Minute = " + localDateTime.getMinute());
        System.out.println("Second = " + localDateTime.getSecond());

        System.out.println();
        System.out.println("LocalDate");
        LocalDate localDate = LocalDate.now();
        System.out.println(localDate);
        System.out.println("Day of week = " + localDate.getDayOfWeek());
        System.out.println("Day of month = " + localDate.getDayOfMonth());
        System.out.println("Day of year = " + localDateTime.getDayOfYear());
        System.out.println("Year = " + localDate.getYear());
        System.out.println("Month = " + localDate.getMonth());

        System.out.println();
        System.out.println("LocalTime");
        LocalTime localTime = LocalTime.now();
        System.out.println(localTime);
        System.out.println("Hour = " + localTime.getHour());
        System.out.println("Minute = " + localTime.getMinute());
        System.out.println("Second = " + localTime.getSecond());

//        Creating Specific dates
        LocalDateTime someLocalDateTime = LocalDateTime.of(
                2000,
                Month.DECEMBER,
                1,
                14,
                55,
                22
        );
        LocalDate someLocalDate = LocalDate.of(
                2000,
                Month.DECEMBER,
                1
        );
        LocalTime someTime = LocalTime.of(
                14,
                55,
                22
        );
    }
}