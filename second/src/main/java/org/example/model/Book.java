package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Year;
import java.util.Objects;

@Data
@AllArgsConstructor
public class Book {
    private Long id;
    private String author;
    private String title;
    private Year publicationYear;
    private int pageCount;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return pageCount == book.pageCount
                && Objects.equals(author, book.author)
                && Objects.equals(title, book.title)
                && Objects.equals(publicationYear, book.publicationYear);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, title, publicationYear, pageCount);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", pageCount=" + pageCount +
                '}';
    }
}