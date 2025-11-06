package com.adapters.input;

import com.domain.model.Person;
import com.ports.Reader;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class XlsxReader implements Reader {
    private static final Logger logger = LoggerFactory.getLogger(XlsxReader.class); // logger

    @Override
    public List<Person> read(String filePath) throws IOException {
        List<Person> people = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath); // opens the file at the specified path, and reads it
                Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // first sheet in EXCEL
            Iterator<Row> rowIterator = sheet.iterator();

            if (!rowIterator.hasNext()) { // verifies if the file it s empty
                logger.warn("XLSX file {} is empty", filePath);
                return people;
            }

            rowIterator.next(); // skip header

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();

                if (row.getPhysicalNumberOfCells() < 5) { // it s supposed to have more than 5 rows
                    logger.warn("Skipping invalid XLSX row at index {}", row.getRowNum());
                    continue;
                }

                Person person = Person.builder() // building a person object using the blueprint from the Person class
                        .id(getCellValue(row.getCell(0)))
                        .firstName(getCellValue(row.getCell(1)))
                        .lastName(getCellValue(row.getCell(2)))
                        .email(getCellValue(row.getCell(3)))
                        .dateOfBirth(getCellValue(row.getCell(4)))
                        .build();

                people.add(person);
            }

            logger.info("Read {} records from XLSX file {}", people.size(), filePath);
        }

        return people;
    }

    private String getCellValue(Cell cell) {
        if (cell == null)
            return "";
        if (cell.getCellType() == CellType.NUMERIC) {
            if (DateUtil.isCellDateFormatted(cell)) {
                return cell.getLocalDateTimeCellValue().toLocalDate().toString();
            }
            return String.valueOf((long) cell.getNumericCellValue());
        }
        return cell.toString().trim();
    }
}
