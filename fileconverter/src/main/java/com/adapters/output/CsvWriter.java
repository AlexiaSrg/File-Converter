package com.adapters.output;

import com.opencsv.CSVWriter;
import com.domain.model.Person;
import com.ports.Writer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter implements Writer {
    private static final Logger logger = LoggerFactory.getLogger(CsvWriter.class);

    @Override
    public void write(String filePath, List<Person> people) throws IOException {
        try (CSVWriter csvWriter = new CSVWriter(new FileWriter(filePath))) {

            // Header
            String[] header = {"id", "firstName", "lastName", "email", "dateOfBirth"};
            csvWriter.writeNext(header);

            // Writting every person
            for (Person person : people) {
                String[] row = {
                        person.getId(),
                        person.getFirstName(),
                        person.getLastName(),
                        person.getEmail(),
                        person.getDateOfBirth()
                };
                csvWriter.writeNext(row);
            }

            logger.info("Successfully wrote {} records to CSV file {}", people.size(), filePath);
        }
    }
}
