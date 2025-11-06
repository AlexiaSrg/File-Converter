package com.domain.service;

import com.domain.model.Person;
import com.ports.Reader;
import com.ports.Writer;
import com.utils.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class ConversionService {
    private static final Logger logger = LoggerFactory.getLogger(ConversionService.class);

    private final Reader reader;
    private final Writer writer;

    // Dependency Injection 
    public ConversionService(Reader reader, Writer writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public void convert(String inputPath, String outputPath) throws IOException {
        logger.info("Starting conversion: {} -> {}", inputPath, outputPath);

        List<Person> people = reader.read(inputPath);

        List<Person> validPeople = people.stream()
                .filter(p -> ValidationUtils.isValidPerson(p))
                .collect(Collectors.toList());

        if (validPeople.isEmpty()) {
            logger.warn("No valid people found to convert!");
        } else {
            writer.write(outputPath, validPeople);
            logger.info("Successfully wrote {} records to {}", validPeople.size(), outputPath);
        }
    }
}