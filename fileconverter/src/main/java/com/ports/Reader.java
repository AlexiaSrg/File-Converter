package com.ports;

import com.domain.model.Person;
import java.io.IOException;
import java.util.List;

public interface Reader {
    List<Person> read(String filePath) throws IOException;
}
