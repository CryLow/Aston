package org.example.dto;

import lombok.Data;

@Data
public class BookDto {
    private Long id;
    private String author;
    private String title;
    private int publicationYear;
    private int pageCount;
}