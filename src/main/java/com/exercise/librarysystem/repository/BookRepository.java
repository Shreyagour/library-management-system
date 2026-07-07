package com.exercise.librarysystem.repository;

import com.exercise.librarysystem.entity.Author;
import com.exercise.librarysystem.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {


    List<Book> findByAuthor(Author author);

    List<Book> findByTitle(String title);

    List<Book> findByPublishDateAfter(LocalDate date);
}
