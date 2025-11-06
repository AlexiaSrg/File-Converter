package com.tests;

import com.domain.model.Person;
import com.utils.ValidationUtils;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidationUtilsTest {

    @Test
    void testValidEmail() {
        assertTrue(ValidationUtils.isValidEmail("john.doe@example.com"));
    }

    @Test
    void testInvalidEmail() {
        assertFalse(ValidationUtils.isValidEmail("invalid-email"));
    }

    @Test
    void testValidDate() {
        assertTrue(ValidationUtils.isValidDate("1990-01-01"));
        assertTrue(ValidationUtils.isValidDate("02/15/1985"));
    }

    @Test
    void testInvalidDate() {
        assertFalse(ValidationUtils.isValidDate("not-a-date"));
    }

    @Test
    void testValidPerson() {
        Person person = new Person("1", "Jane", "Doe", "jane.doe@example.com", "1990-01-01");
        assertTrue(ValidationUtils.isValidPerson(person));
    }

    @Test
    void testInvalidPerson() {
        Person person = new Person("2", "John", "Smith", "bad-email", "2020-30-01");
        assertFalse(ValidationUtils.isValidPerson(person));
    }
}
