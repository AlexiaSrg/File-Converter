# MULTI FORMAT FILE CONVERTER

## CONTENT

1.  DESCRIPTION

  Java Application that reads, converts and writes data from files in various formats(JSON, CSV, XLSX).
The way it works it's that it reads data from an input file, parses them into an internal model using the `Person` class, then exports the data into an output file in the wanted format.

2.  FUNCTIONALITIES

- it accepts input files in formats of type: '.csv','.json','.xlsx';

- exports files in formats: '.csv','.json','.xlsx';

- validates email and DOB(date of birth);

- detalied logging for conversion using SLF4J+LOGBACK;

- unit testing with JUnit and Mockito;

- structure based on the Hexagonal Architecture and Dependency Injection


3. TECHNOLOGIES USED:

- **Lombok** Library in order to reduce the boilerplate

- **External Java Libraries**: Jackson for JSON, OpenCSV for CSV, Apache POI for XLSX 

- **Logging**:SLF4J + Logback for errors and validations

- **Testing**: Mockito and JUnit

- **Build Tool**: Maven


4. SYSTEM REQUIREMENTS

- Java 17+
- Maven

5. HOW TO USE

First, to ensure the good functionality of this app, it is recommended to use the following command:

```bash
mvn clean package
```

This way, we make sure that the jar archive doesn't contain unwanted files that can cause errors to occur.

Second, the user can choose the file that we want to convert. For the sake of the exercise, the folder 'resources' (`src/main/resources`) contains 3 sample files: `people.csv`, `people.json`n and `people.xlsx`. Every file contains the data of 3 people(id,first name,last name,email and date of birth). In order to start the conversion, we have to use the next commands in the IDE's terminal:

# CSV->JSON

java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.csv outputfiles/output.json json

# CSV->XLSX
java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.csv outputfiles/output.xlsx xlsx

# JSON->CSV
java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.json outputfiles/output.csv csv

# JSON->XLSX
java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.json outputfiles/output.xlsx xlsx

# XLSX->JSON
java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.xlsx outputfiles/output.json json

# XLSX->CSV
java -jar target/fileconverter-1.0-SNAPSHOT-shaded.jar src/main/resources/people.xlsx outputfiles/output.csv csv

After converting, the output files will be created in `fileconverter/outputfiles`

6. TESTING

This project includes unit tests written with **JUnit 5** and **Mockito**.  
The tests verify that:

- Conversion works correctly with valid input (`ConversionServiceTest`)
- Invalid records (wrong email or date) are filtered out
- Utility methods for validation (`ValidationUtilsTest`) behave as expected

To run all tests, use:

```bash
mvn test

```

If successful, Maven will display a BUILD SUCCESS message. For detailed test results, check the reports in: `target/surefire-reports/`







