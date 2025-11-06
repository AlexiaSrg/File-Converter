package com.ports;

import com.domain.model.Person;
import java.io.IOException;
import java.util.List;

public interface Writer {
    void write(String filePath, List<Person> people) throws IOException;
}
