package com.adapters.output;

import com.domain.model.Person;
import com.ports.Writer;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class XlsxWriter implements Writer {
    private static final Logger logger = LoggerFactory.getLogger(XlsxWriter.class);

    @Override
    public void write(String filePath, List<Person> people) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("People");

            // Header
            Row headerRow = sheet.createRow(0);
            String[] headers = {"id", "firstName", "lastName", "email", "dateOfBirth"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // Writting the person's details
            int rowNum = 1;
            for (Person person : people) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(person.getId());
                row.createCell(1).setCellValue(person.getFirstName());
                row.createCell(2).setCellValue(person.getLastName());
                row.createCell(3).setCellValue(person.getEmail());
                row.createCell(4).setCellValue(person.getDateOfBirth());
            }

            
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Writting the file at a specified path
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

            logger.info("Successfully wrote {} records to XLSX file {}", people.size(), filePath);
        }
    }
}
