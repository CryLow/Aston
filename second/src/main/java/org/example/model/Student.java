package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Student {
    private Long id;
    private Long groupId;
    private String firstName;
    private String secondName;
    private List<Book> borrowedBooks;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", groupId=" + groupId +
                ", firstName='" + firstName + '\'' +
                ", secondName='" + secondName + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                '}';
    }
}