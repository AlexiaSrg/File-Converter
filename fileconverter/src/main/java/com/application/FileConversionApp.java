package com.application;


import com.domain.service.ConversionService;
import com.adapters.input.CsvReader;
import com.adapters.input.JsonReader;
import com.adapters.input.XlsxReader;
import com.adapters.output.CsvWriter;
import com.adapters.output.JsonWriter;
import com.adapters.output.XlsxWriter;
import com.ports.Reader;
import com.ports.Writer;

import java.util.Locale;

public class FileConversionApp {

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java FileConversionApp <inputFile> <outputFile> <outputFormat>");//the argument line(when using java -jar...)
            System.exit(1);
        }

        String inputFile = args[0];
        String outputFile = args[1];
        String outputFormat = args[2].toLowerCase(Locale.ROOT);

        Reader reader = getReaderForFile(inputFile); //chooses the right reader for the wanted format
        if (reader == null) {
            System.err.println("Unsupported input file format: " + inputFile);
            System.exit(1);
        }

        Writer writer = getWriterForFormat(outputFormat); //chooses the right writer for the wanted format
        if (writer == null) {
            System.err.println("Unsupported output format: " + outputFormat);
            System.exit(1);
        }

        ConversionService conversionService = new ConversionService(reader, writer); // creating an object of type conversion service(using dependency injection)

        try {
            conversionService.convert(inputFile, outputFile);
            System.out.println("Conversion successful!");
        } catch (Exception e) {
            System.err.println("Conversion failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Reader getReaderForFile(String filename) { // method for choosing the right reader 
        String lower = filename.toLowerCase(Locale.ROOT);
        if (lower.endsWith(".csv")) {
            return new CsvReader();
        } else if (lower.endsWith(".json")) {
            return new JsonReader();
        } else if (lower.endsWith(".xlsx")) {
            return new XlsxReader();
        }
        return null;
    }

    private static Writer getWriterForFormat(String format) {// method for choosing the right writer
        switch (format) {
            case "csv":
                return new CsvWriter();
            case "json":
                return new JsonWriter();
            case "xlsx":
                return new XlsxWriter();
            default:
                return null;
        }
    }
}
