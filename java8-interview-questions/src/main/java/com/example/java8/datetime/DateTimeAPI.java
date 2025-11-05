package com.example.java8.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * Date/Time API Examples
 * 
 * Java 8 introduced new Date/Time API (java.time package)
 * - LocalDate: Date without time
 * - LocalTime: Time without date
 * - LocalDateTime: Date and time
 * - ZonedDateTime: Date and time with timezone
 * - Period and Duration: For date/time differences
 */
public class DateTimeAPI {
    
    public static void main(String[] args) {
        System.out.println("=== Date/Time API Examples ===\n");
        
        // Example 1: LocalDate
        example1_LocalDate();
        
        // Example 2: LocalTime
        example2_LocalTime();
        
        // Example 3: LocalDateTime
        example3_LocalDateTime();
        
        // Example 4: ZonedDateTime
        example4_ZonedDateTime();
        
        // Example 5: Period and Duration
        example5_PeriodAndDuration();
        
        // Example 6: Formatting and Parsing
        example6_FormattingAndParsing();
        
        // Example 7: Date Calculations
        example7_DateCalculations();
        
        // Example 8: Converting to Legacy Date
        example8_ConvertingToLegacyDate();
    }
    
    // Example 1: LocalDate
    private static void example1_LocalDate() {
        System.out.println("Example 1: LocalDate");
        System.out.println("--------------------");
        
        // Current date
        LocalDate today = LocalDate.now();
        System.out.println("Today: " + today);
        
        // Specific date
        LocalDate specificDate = LocalDate.of(2024, 1, 15);
        System.out.println("Specific date: " + specificDate);
        
        // Parse from string
        LocalDate parsedDate = LocalDate.parse("2024-12-25");
        System.out.println("Parsed date: " + parsedDate);
        
        // Get components
        System.out.println("Year: " + today.getYear());
        System.out.println("Month: " + today.getMonth());
        System.out.println("Day: " + today.getDayOfMonth());
        System.out.println("Day of week: " + today.getDayOfWeek());
        System.out.println();
    }
    
    // Example 2: LocalTime
    private static void example2_LocalTime() {
        System.out.println("Example 2: LocalTime");
        System.out.println("---------------------");
        
        // Current time
        LocalTime now = LocalTime.now();
        System.out.println("Current time: " + now);
        
        // Specific time
        LocalTime specificTime = LocalTime.of(14, 30, 45);
        System.out.println("Specific time: " + specificTime);
        
        // Parse from string
        LocalTime parsedTime = LocalTime.parse("09:30:00");
        System.out.println("Parsed time: " + parsedTime);
        
        // Get components
        System.out.println("Hour: " + now.getHour());
        System.out.println("Minute: " + now.getMinute());
        System.out.println("Second: " + now.getSecond());
        System.out.println();
    }
    
    // Example 3: LocalDateTime
    private static void example3_LocalDateTime() {
        System.out.println("Example 3: LocalDateTime");
        System.out.println("-------------------------");
        
        // Current date and time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current date and time: " + now);
        
        // Specific date and time
        LocalDateTime specific = LocalDateTime.of(2024, 1, 15, 14, 30, 45);
        System.out.println("Specific date and time: " + specific);
        
        // Combine LocalDate and LocalTime
        LocalDate date = LocalDate.of(2024, 1, 15);
        LocalTime time = LocalTime.of(14, 30);
        LocalDateTime combined = LocalDateTime.of(date, time);
        System.out.println("Combined: " + combined);
        System.out.println();
    }
    
    // Example 4: ZonedDateTime
    private static void example4_ZonedDateTime() {
        System.out.println("Example 4: ZonedDateTime");
        System.out.println("------------------------");
        
        // Current time in system default timezone
        ZonedDateTime now = ZonedDateTime.now();
        System.out.println("Current time (default zone): " + now);
        
        // Specific timezone
        ZonedDateTime newYork = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("New York time: " + newYork);
        
        // Tokyo timezone
        ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        System.out.println("Tokyo time: " + tokyo);
        System.out.println();
    }
    
    // Example 5: Period and Duration
    private static void example5_PeriodAndDuration() {
        System.out.println("Example 5: Period and Duration");
        System.out.println("------------------------------");
        
        // Period - difference between dates
        LocalDate date1 = LocalDate.of(2020, 1, 1);
        LocalDate date2 = LocalDate.of(2024, 1, 1);
        Period period = Period.between(date1, date2);
        System.out.println("Period between " + date1 + " and " + date2 + ":");
        System.out.println("  Years: " + period.getYears());
        System.out.println("  Months: " + period.getMonths());
        System.out.println("  Days: " + period.getDays());
        
        // Duration - difference between times
        LocalTime time1 = LocalTime.of(10, 0);
        LocalTime time2 = LocalTime.of(14, 30);
        Duration duration = Duration.between(time1, time2);
        System.out.println("Duration between " + time1 + " and " + time2 + ":");
        System.out.println("  Hours: " + duration.toHours());
        System.out.println("  Minutes: " + duration.toMinutes());
        System.out.println();
    }
    
    // Example 6: Formatting and Parsing
    private static void example6_FormattingAndParsing() {
        System.out.println("Example 6: Formatting and Parsing");
        System.out.println("---------------------------------");
        
        LocalDateTime now = LocalDateTime.now();
        
        // Format using predefined formatters
        DateTimeFormatter formatter1 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        System.out.println("ISO format: " + now.format(formatter1));
        
        // Custom format
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Custom format: " + now.format(customFormatter));
        
        // Parse
        String dateString = "15-01-2024 14:30:00";
        LocalDateTime parsed = LocalDateTime.parse(dateString, customFormatter);
        System.out.println("Parsed: " + parsed);
        System.out.println();
    }
    
    // Example 7: Date Calculations
    private static void example7_DateCalculations() {
        System.out.println("Example 7: Date Calculations");
        System.out.println("-----------------------------");
        
        LocalDate today = LocalDate.now();
        
        // Add days
        LocalDate after10Days = today.plusDays(10);
        System.out.println("After 10 days: " + after10Days);
        
        // Add months
        LocalDate after3Months = today.plusMonths(3);
        System.out.println("After 3 months: " + after3Months);
        
        // Add years
        LocalDate after1Year = today.plusYears(1);
        System.out.println("After 1 year: " + after1Year);
        
        // Subtract days
        LocalDate before10Days = today.minusDays(10);
        System.out.println("Before 10 days: " + before10Days);
        
        // Using ChronoUnit
        LocalDate nextWeek = today.plus(1, ChronoUnit.WEEKS);
        System.out.println("Next week: " + nextWeek);
        System.out.println();
    }
    
    // Example 8: Converting to Legacy Date
    private static void example8_ConvertingToLegacyDate() {
        System.out.println("Example 8: Converting to Legacy Date");
        System.out.println("------------------------------------");
        
        // LocalDateTime to Date
        LocalDateTime localDateTime = LocalDateTime.now();
        Date date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
        System.out.println("LocalDateTime: " + localDateTime);
        System.out.println("Legacy Date: " + date);
        
        // Date to LocalDateTime
        LocalDateTime fromDate = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
        System.out.println("Converted back: " + fromDate);
        System.out.println();
    }
}

