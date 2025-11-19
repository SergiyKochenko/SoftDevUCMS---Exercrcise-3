package Utilities;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility
 * ---------------------------------------------------------
 * Provides reusable utility methods for UCMS CLI applications,
 * such as menu display, input prompts, and input validation.
 *
 * Responsibilities:
 *  - Print formatted menus with borders and centered titles.
 *  - Collect user input for menu selections.
 *  - Provide consistent input prompt formatting.
 *  - Validate various types of user input (email, phone, dates, etc.)
 */
public class Utility {

    // Regular expression patterns for validation
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^[0-9+\\-().\\s]{7,20}$"
    );
    private static final Pattern NAME_PATTERN = Pattern.compile(
        "^[A-Za-z\\s'-]{2,50}$"
    );
    private static final Pattern CODE_PATTERN = Pattern.compile(
        "^[A-Z0-9]{2,10}$"
    );

    /**
     * Prints a formatted menu with a title and a list of options.
     * Prompts the user to select an option by entering a number with validation.
     *
     * @param title   the menu title to display at the top
     * @param options the array of menu options to display
     * @return the user's selected menu option as an integer
     */
    public static int printMenu(String title, String[] options) {
        int menuWidth = 60; // Total width of menu border

        // Print top border
        System.out.println("=".repeat(menuWidth));

        // Center and print the title
        int padding = (menuWidth - title.length()) / 2;
        System.out.printf("%" + padding + "s%s%n", "", title.toUpperCase());

        // Print bottom border
        System.out.println("=".repeat(menuWidth));

        // Print menu options numbered starting from 1
        for (int i = 0; i < options.length; i++) {
            System.out.printf("    %d. %s%n", i + 1, options[i]);
        }

        // Print bottom border again for separation
        System.out.println("*".repeat(menuWidth));

        // Prompt the user for input with validation
        return getValidMenuChoice(1, options.length);
    }

    /**
     * Prints a formatted input prompt with a title.
     * Useful for sections where the user needs to provide input.
     *
     * @param title     the title to display in the prompt
     * @param menuWidth the width of the menu border
     */
    public static void printInputPromptMenu(String title, int menuWidth) {
        // Print top border
        System.out.println("=".repeat(menuWidth));

        // Center and print the title
        int padding = (menuWidth - title.length()) / 2;
        System.out.printf("%" + padding + "s%s%n", "", title.toUpperCase());

        // Print bottom border
        System.out.println("=".repeat(menuWidth));
    }

    // ==================== VALIDATION METHODS ====================

    /**
     * Validates and gets a menu choice within the specified range.
     *
     * @param min minimum valid choice
     * @param max maximum valid choice
     * @return validated menu choice
     */
    public static int getValidMenuChoice(int min, int max) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter your choice: ");
            try {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    
                    if (choice >= min && choice <= max) {
                        valid = true;
                    } else {
                        System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
                scanner.nextLine(); // Clear buffer
            }
        }
        return choice;
    }

    /**
     * Validates email format.
     *
     * @param email the email address to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Gets a valid email from user input.
     *
     * @param prompt the prompt message to display
     * @return validated email address
     */
    public static String getValidEmail(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String email;
        
        while (true) {
            System.out.print(prompt);
            email = scanner.nextLine().trim();
            
            if (isValidEmail(email)) {
                return email;
            } else {
                System.out.println("Invalid email format. Please enter a valid email (e.g., user@example.com)");
            }
        }
    }

    /**
     * Validates phone number format.
     *
     * @param phone the phone number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Gets a valid phone number from user input.
     *
     * @param prompt the prompt message to display
     * @return validated phone number
     */
    public static String getValidPhone(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String phone;
        
        while (true) {
            System.out.print(prompt);
            phone = scanner.nextLine().trim();
            
            if (isValidPhone(phone)) {
                return phone;
            } else {
                System.out.println("Invalid phone format. Please enter a valid phone number (7-20 digits)");
            }
        }
    }

    /**
     * Validates name format (alphabetic characters, spaces, hyphens, apostrophes).
     *
     * @param name the name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return NAME_PATTERN.matcher(name.trim()).matches();
    }

    /**
     * Gets a valid name from user input.
     *
     * @param prompt the prompt message to display
     * @return validated name
     */
    public static String getValidName(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String name;
        
        while (true) {
            System.out.print(prompt);
            name = scanner.nextLine().trim();
            
            if (isValidName(name)) {
                return name;
            } else {
                System.out.println("Invalid name. Please use only letters, spaces, hyphens, and apostrophes (2-50 characters)");
            }
        }
    }

    /**
     * Validates date format (YYYY-MM-DD) and checks if it's a valid date.
     *
     * @param date the date string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate parsedDate = LocalDate.parse(date.trim(), formatter);
            
            // Check if date is not in the future for birth dates
            LocalDate now = LocalDate.now();
            return !parsedDate.isAfter(now);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Gets a valid date from user input.
     *
     * @param prompt the prompt message to display
     * @return validated date string
     */
    public static String getValidDate(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String date;
        
        while (true) {
            System.out.print(prompt);
            date = scanner.nextLine().trim();
            
            if (isValidDate(date)) {
                return date;
            } else {
                System.out.println("Invalid date. Please use format YYYY-MM-DD (e.g., 2000-05-15) and ensure date is not in the future");
            }
        }
    }

    /**
     * Validates code format (uppercase letters and numbers).
     *
     * @param code the code to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return false;
        }
        return CODE_PATTERN.matcher(code.trim().toUpperCase()).matches();
    }

    /**
     * Gets a valid code from user input.
     *
     * @param prompt the prompt message to display
     * @return validated code (uppercase)
     */
    public static String getValidCode(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String code;
        
        while (true) {
            System.out.print(prompt);
            code = scanner.nextLine().trim().toUpperCase();
            
            if (isValidCode(code)) {
                return code;
            } else {
                System.out.println("Invalid code. Please use 2-10 uppercase letters and numbers only");
            }
        }
    }

    /**
     * Gets a valid positive integer from user input.
     *
     * @param prompt the prompt message to display
     * @param min minimum allowed value
     * @param max maximum allowed value
     * @return validated integer
     */
    public static int getValidInt(String prompt, int min, int max) {
        Scanner scanner = new Scanner(System.in);
        int value;
        
        while (true) {
            System.out.print(prompt);
            try {
                if (scanner.hasNextInt()) {
                    value = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    
                    if (value >= min && value <= max) {
                        return value;
                    } else {
                        System.out.println("Value must be between " + min + " and " + max);
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Gets a non-empty string from user input.
     *
     * @param prompt the prompt message to display
     * @return non-empty string
     */
    public static String getNonEmptyString(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String input;
        
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            
            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("Input cannot be empty. Please try again.");
            }
        }
    }

    /**
     * Validates if a string contains only alphanumeric characters and spaces.
     *
     * @param input the string to validate
     * @param minLength minimum length
     * @param maxLength maximum length
     * @return true if valid, false otherwise
     */
    public static boolean isValidAlphanumeric(String input, int minLength, int maxLength) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        String trimmed = input.trim();
        return trimmed.length() >= minLength && 
               trimmed.length() <= maxLength &&
               trimmed.matches("[A-Za-z0-9\\s]+");
    }

    /**
     * Gets a validated yes/no response from user.
     *
     * @param prompt the prompt message to display
     * @return true for yes, false for no
     */
    public static boolean getYesNoResponse(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String response;
        
        while (true) {
            System.out.print(prompt + " (Y/N): ");
            response = scanner.nextLine().trim().toUpperCase();
            
            if (response.equals("Y") || response.equals("YES")) {
                return true;
            } else if (response.equals("N") || response.equals("NO")) {
                return false;
            } else {
                System.out.println("Invalid response. Please enter Y or N.");
            }
        }
    }
}
