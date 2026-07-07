package com.exercise.librarysystem.service;

import com.exercise.librarysystem.entity.Author;
import com.exercise.librarysystem.entity.Book;
import com.exercise.librarysystem.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    @Transactional
    public void createAuthor(String title){
        Author author = new Author();
        author.setName(title);
        author.setBooks(new ArrayList<Book>());
        authorRepository.save(author);
    }

    @Transactional
    public void deleteAuthor(Long id){
        Author author = authorRepository.findById(id).orElseThrow(()->new RuntimeException("Author not found"));
        authorRepository.delete(author);
    }

    @Transactional
    public void findAuthorByName(String name){
       Author author= authorRepository.findByName(name);
       System.out.println(author);
    }


}
