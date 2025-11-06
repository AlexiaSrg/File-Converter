package com.adapters.output;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.domain.model.Person;
import com.ports.Writer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonWriter implements Writer {
    private static final Logger logger = LoggerFactory.getLogger(JsonWriter.class);
    private final ObjectMapper objectMapper;

    public JsonWriter() {
        objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT); // pretty print
    }

    @Override
    public void write(String filePath, List<Person> people) throws IOException {
        logger.info("Writing JSON file: {}", filePath);
        objectMapper.writeValue(new File(filePath), people);   // Writting the file at a specified path
        logger.info("Successfully wrote {} records to JSON file {}", people.size(), filePath);
    }
}
