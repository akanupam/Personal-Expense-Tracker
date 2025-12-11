package com.expensetracker.utils;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for date-related operations.
 * Provides helper methods for parsing and formatting dates.
 */
public class DateUtils {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

    /**
     * Parses a date string in yyyy-MM-dd format.
     *
     * @param dateString The date string to parse
     * @return LocalDate object if parsing successful, null otherwise
     */
    public static LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Parses a year-month string in yyyy-MM format.
     *
     * @param monthString The month string to parse
     * @return YearMonth object if parsing successful, null otherwise
     */
    public static YearMonth parseYearMonth(String monthString) {
        try {
            return YearMonth.parse(monthString, MONTH_FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Formats a LocalDate as a string in yyyy-MM-dd format.
     *
     * @param date The date to format
     * @return Formatted date string
     */
    public static String formatDate(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }

    /**
     * Formats a YearMonth as a string in yyyy-MM format.
     *
     * @param yearMonth The year-month to format
     * @return Formatted month string
     */
    public static String formatYearMonth(YearMonth yearMonth) {
        return yearMonth.format(MONTH_FORMATTER);
    }

    /**
     * Gets the current date.
     *
     * @return Current LocalDate
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Gets the current year-month.
     *
     * @return Current YearMonth
     */
    public static YearMonth getCurrentYearMonth() {
        return YearMonth.now();
    }

    /**
     * Validates if a date string is in the correct format (yyyy-MM-dd).
     *
     * @param dateString The date string to validate
     * @return true if valid format, false otherwise
     */
    public static boolean isValidDateFormat(String dateString) {
        return parseDate(dateString) != null;
    }

    /**
     * Validates if a month string is in the correct format (yyyy-MM).
     *
     * @param monthString The month string to validate
     * @return true if valid format, false otherwise
     */
    public static boolean isValidMonthFormat(String monthString) {
        return parseYearMonth(monthString) != null;
    }
}
