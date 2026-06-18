/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author amech
 */
/**
 * Provides validation methods for user input.
 * Validates email addresses, names, and numeric input.
 */
public class ValidationHelper {
    
    /**
     * Validates email format
     * @param email Email address to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Validates name (only letters and spaces, 2-50 characters)
     * @param name Name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.matches("^[a-zA-Z\\s]{2,50}$");
    }
    
    /**
     * Validates if string is a valid integer
     * @param input String to validate
     * @return true if valid number, false otherwise
     */
    public static boolean isValidNumber(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Validates if string is a positive integer
     * @param input String to validate
     * @return true if positive integer, false otherwise
     */
    public static boolean isPositiveInteger(String input) {
        if (!isValidNumber(input)) {
            return false;
        }
        return Integer.parseInt(input) > 0;
    }
    
    /**
     * Validates ticket count against maximum available
     * @param count Requested ticket count
     * @param maxAvailable Maximum available tickets
     * @return true if valid count, false otherwise
     */
    public static boolean isValidTicketCount(int count, int maxAvailable) {
        return count > 0 && count <= maxAvailable;
    }
    
    /**
     * Gets appropriate validation error message
     * @param fieldName Name of the field being validated
     * @param value The value that failed validation
     * @return User-friendly error message
     */
    public static String getValidationMessage(String fieldName, String value) {
        if (fieldName.equalsIgnoreCase("email")) {
            return "Please enter a valid email address (e.g., example@email.com)";
        } else if (fieldName.equalsIgnoreCase("name")) {
            return "Please enter a valid name (letters and spaces only, 2-50 characters)";
        } else if (fieldName.equalsIgnoreCase("number")) {
            return "Please enter a valid number";
        }
        return "Invalid input for " + fieldName;
    }
}
