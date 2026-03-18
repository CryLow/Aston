package org.example.dto;

import lombok.Data;
import java.util.List;

@Data
public class StudentDto {
    private Long id;
    private Long groupId;
    private String firstName;
    private String secondName;
    private List<BookDto> borrowedBooks;
}
