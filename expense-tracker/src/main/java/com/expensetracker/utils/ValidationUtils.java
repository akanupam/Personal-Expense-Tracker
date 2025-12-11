package com.expensetracker.utils;

/**
 * Utility class for input validation.
 * Provides helper methods for validating user input.
 */
public class ValidationUtils {

    /**
     * Validates that an amount is positive and non-zero.
     *
     * @param amount The amount to validate
     * @return true if amount is valid (greater than 0), false otherwise
     */
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    /**
     * Validates that a category is not null or empty.
     *
     * @param category The category to validate
     * @return true if category is valid, false otherwise
     */
    public static boolean isValidCategory(String category) {
        return category != null && !category.trim().isEmpty();
    }

    /**
     * Validates that a description is not null or empty.
     *
     * @param description The description to validate
     * @return true if description is valid, false otherwise
     */
    public static boolean isValidDescription(String description) {
        return description != null && !description.trim().isEmpty();
    }

    /**
     * Validates that a string can be parsed as a double.
     *
     * @param value The string to validate
     * @return true if string is a valid double, false otherwise
     */
    public static boolean isValidDouble(String value) {
        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates that a string can be parsed as a long.
     *
     * @param value The string to validate
     * @return true if string is a valid long, false otherwise
     */
    public static boolean isValidLong(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates that a string is not null or empty.
     *
     * @param value The string to validate
     * @return true if string is not null or empty, false otherwise
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Trims a string and returns null if it's empty.
     *
     * @param value The string to sanitize
     * @return Trimmed string or null if empty
     */
    public static String sanitizeInput(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
