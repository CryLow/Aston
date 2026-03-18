package org.example.mapper;

import org.example.dto.StudentDto;
import org.example.model.Book;
import org.example.model.Student;

import java.util.List;
import java.util.Objects;

public final class StudentMapper {

    private StudentMapper(){}

    public static Student toStudent(StudentDto studentDto){
        Objects.requireNonNull(studentDto);

        List<Book> books = studentDto.getBorrowedBooks()
                .stream()
                .map(BookMapper::toBook)
                .toList();

        return new Student(
                studentDto.getId(),
                studentDto.getGroupId(),
                studentDto.getFirstName(),
                studentDto.getSecondName(),
                books
        );
    }
}