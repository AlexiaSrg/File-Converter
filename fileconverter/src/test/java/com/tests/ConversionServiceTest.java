package com.tests;

import com.domain.model.Person;
import com.domain.service.ConversionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.ports.Reader;
import com.ports.Writer;

import java.io.IOException;
import java.util.List;

import static org.mockito.Mockito.*;

public class ConversionServiceTest {

    private Reader reader;
    private Writer writer;
    private ConversionService service;

    @BeforeEach
    public void setup() {
        reader = mock(Reader.class);
        writer = mock(Writer.class);
        service = new ConversionService(reader, writer);
    }

    @Test
    public void testConvert_withValidData_writesOutput() throws IOException {
        List<Person> people = List.of(
            new Person("1", "John", "Doe", "john.doe@example.com", "1990-01-01"),
            new Person("2", "Jane", "Smith", "jane.smith@example.com", "02/15/1985")
        );

        when(reader.read(anyString())).thenReturn(people);

        service.convert("input.csv", "output.json");

        verify(writer, times(1)).write(eq("output.json"), anyList());
    }

    @Test
    public void testConvert_withInvalidData_filtersOutInvalid() throws IOException {
        List<Person> people = List.of(
            new Person("1", "John", "Doe", "bad-email", "1990-01-01"),
            new Person("2", "Jane", "Smith", "jane.smith@example.com", "invalid-date")
        );

        when(reader.read(anyString())).thenReturn(people);

        service.convert("input.csv", "output.json");

        // Writer should not be called because all are invalid
        verify(writer, never()).write(anyString(), anyList());
    }
}
