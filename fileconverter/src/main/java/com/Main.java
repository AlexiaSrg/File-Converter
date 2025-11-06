package com;

import com.config.AppConfig;
import com.domain.service.ConversionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Usage: java -jar file-converter.jar <inputFile> <outputFile> <outputFormat>");
            System.err.println("outputFormat: json, csv, xlsx");
            System.exit(1);
        }

        String inputFile = args[0];
        String outputFile = args[1];
        String outputFormat = args[2].toLowerCase();

        try {
            ConversionService service = AppConfig.conversionService(inputFile, outputFormat);
            service.convert(inputFile, outputFile);
            logger.info("Conversion finished successfully.");
        } catch (IllegalArgumentException e) {
            logger.error("Invalid argument: {}", e.getMessage());
            System.err.println("Error: " + e.getMessage());
            System.exit(2);
        } catch (IOException e) {
            logger.error("IO error during conversion: ", e);
            System.err.println("IO Error: " + e.getMessage());
            System.exit(3);
        }
    }
}
