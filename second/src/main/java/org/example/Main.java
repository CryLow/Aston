package org.example;

import org.example.dto.StudentDto;
import org.example.mapper.StudentMapper;
import org.example.model.Book;
import org.example.model.Student;
import org.example.reader.JsonReader;

import java.time.Year;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<StudentDto> studentDto = JsonReader.readStudents("data.json");

        List<Student> students = studentDto.stream()
                .map(StudentMapper::toStudent)
                .toList();

        students.stream()
                .peek(System.out::println)
                .map(Student::getBorrowedBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPageCount))
                .distinct()
                .filter(book -> book.getPublicationYear().isAfter(Year.of(2000)))
                .limit(3)
                .map(Book::getPublicationYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Такая книга отсутствует")
                );
    }
}