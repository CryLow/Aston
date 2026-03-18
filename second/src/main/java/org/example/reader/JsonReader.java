package org.example.reader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.StudentDto;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class JsonReader {
    private final static ObjectMapper objectMapper = new ObjectMapper();

    private JsonReader() {
    }

    public static List<StudentDto> readStudents(String path) {
        try {
            try (InputStream inputStream =
                         JsonReader.class.getClassLoader().getResourceAsStream(path)) {
                if (inputStream == null) {
                    throw new RuntimeException("Файл не найден: " + path);
                }

                if (inputStream.available() == 0) {
                    throw new RuntimeException("Файл пустой");
                }

                List<StudentDto> students = objectMapper.readValue(
                        inputStream,
                        new TypeReference<List<StudentDto>>() {
                        }
                );

                if (students == null || students.isEmpty())
                    throw new RuntimeException("Список студентов пустой");
                return students;
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла: " + path, e);
        }
    }
}
