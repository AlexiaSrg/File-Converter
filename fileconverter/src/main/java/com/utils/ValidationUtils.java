package com.utils;

import com.domain.model.Person;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class ValidationUtils {

    // regex for the email pattern
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    // multiple date format
    private static final List<DateTimeFormatter> DATE_FORMATS = Arrays.asList(
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("MM/dd/yyyy"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy")
    );

    public static boolean isValidPerson(Person person) {
        return isValidEmail(person.getEmail()) && isValidDate(person.getDateOfBirth());
    }

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidDate(String date) {
        if (date == null) return false;
        for (DateTimeFormatter formatter : DATE_FORMATS) {
            try {
                LocalDate.parse(date, formatter);
                return true;
            } catch (DateTimeParseException ignored) {
            }
        }
        return false;
    }
}