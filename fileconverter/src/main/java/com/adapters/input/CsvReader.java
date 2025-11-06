package com.adapters.input;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import com.domain.model.Person;
import com.ports.Reader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvReader implements Reader {
    private static final Logger logger = LoggerFactory.getLogger(CsvReader.class); // logger object for displaying info
                                                                                   // in console

    @Override
    public List<Person> read(String filePath) throws IOException { // reading method which receives the file path as
                                                                   // parameter,return a person list, and throws
                                                                   // exeptions in case that the file cannot pe read
        List<Person> people = new ArrayList<>();

        try (CSVReader csvReader = new CSVReader(new FileReader(filePath))) {//try-catch method 
            List<String[]> rows = csvReader.readAll();

            if (rows.isEmpty()) {
                logger.warn("CSV file {} is empty", filePath); //warning in case that the CSV file it's empty
                return people;
            }

            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                if (row.length < 5) {
                    logger.warn("Skipping invalid CSV row at index {}: not enough columns", i); //warning in case that the CSV file has less than 5 rows
                    continue;
                }

                Person person = Person.builder() //creating the person object using the blueprint from the person class, (with Lombok)
                        .id(row[0].trim())
                        .firstName(row[1].trim())
                        .lastName(row[2].trim())
                        .email(row[3].trim())
                        .dateOfBirth(row[4].trim())
                        .build();

                people.add(person);
            }

            logger.info("Read {} records from CSV file {}", people.size(), filePath); //displaying in console how many people were read

        } catch (CsvException e) {
            throw new IOException("Error reading CSV file: " + filePath, e);
        }

        return people;
    }
}