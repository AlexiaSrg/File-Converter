package com.config;


import com.adapters.input.CsvReader;
import com.adapters.input.JsonReader;
import com.adapters.input.XlsxReader;
import com.adapters.output.CsvWriter;
import com.adapters.output.JsonWriter;
import com.adapters.output.XlsxWriter;
import com.domain.service.ConversionService;
import com.ports.Reader;
import com.ports.Writer;

public class AppConfig {

   
    public static Reader readerForFile(String inputFile) {
        String ext = getFileExtension(inputFile);
        return switch (ext) {
            case "csv" -> new CsvReader();
            case "json" -> new JsonReader();
            case "xlsx" -> new XlsxReader();
            default -> throw new IllegalArgumentException("Unsupported input file format: " + ext);
        };
    }


    public static Writer writerForFormat(String outputFormat) {
        return switch (outputFormat.toLowerCase()) {
            case "csv" -> new CsvWriter();
            case "json" -> new JsonWriter();
            case "xlsx" -> new XlsxWriter();
            default -> throw new IllegalArgumentException("Unsupported output format: " + outputFormat);
        };
    }

    public static ConversionService conversionService(String inputFile, String outputFormat) {
        Reader reader = readerForFile(inputFile);
        Writer writer = writerForFormat(outputFormat);
        return new ConversionService(reader, writer);
    }

    private static String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf('.');
        if (lastDot == -1 || lastDot == filename.length() - 1) {
            throw new IllegalArgumentException("File has no extension: " + filename);
        }
        return filename.substring(lastDot + 1).toLowerCase();
    }
}
