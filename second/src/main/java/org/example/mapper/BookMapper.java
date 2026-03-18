package org.example.mapper;

import org.example.dto.BookDto;
import org.example.model.Book;

import java.time.Year;
import java.util.Objects;

public final class BookMapper {

    private BookMapper(){}

    public static Book toBook(BookDto bookDto) {
        Objects.requireNonNull(bookDto);

        return new Book(
                bookDto.getId(),
                bookDto.getAuthor(),
                bookDto.getTitle(),
                Year.of(bookDto.getPublicationYear()),
                bookDto.getPageCount()
        );
    }
}