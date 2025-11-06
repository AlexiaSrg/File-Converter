package com.adapters.input;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.domain.model.Person;
import com.ports.Reader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonReader implements Reader {
    private static final Logger logger = LoggerFactory.getLogger(JsonReader.class); // logger for displaying info in
                                                                                    // console
    private final ObjectMapper objectMapper = new ObjectMapper(); // object used for conversion

    @Override
    public List<Person> read(String filePath) throws IOException {
        logger.info("Reading JSON file: {}", filePath);
        File file = new File(filePath); // creates a file object which represents the file specified at a specified path

        if (!file.exists()) {
            throw new IOException("File not found: " + filePath); // if the file doesn t exist, throw an error
        }

        List<Person> people = objectMapper.readValue(file, new TypeReference<List<Person>>() {
        }); // reading the json file
        logger.info("Read {} records from JSON file {}", people.size(), filePath);

        return people;
    }
}
