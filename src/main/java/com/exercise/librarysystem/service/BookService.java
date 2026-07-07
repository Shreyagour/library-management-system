package com.exercise.librarysystem.service;

import com.exercise.librarysystem.entity.Author;
import com.exercise.librarysystem.entity.Book;
import com.exercise.librarysystem.repository.AuthorRepository;
import com.exercise.librarysystem.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;


    @Transactional
    public void createBook(String title, LocalDate date, Long authorId){
        Book book = new Book();
        book.setTitle(title);
        book.setPublishDate(date);
        Author author=authorRepository.findById(authorId).orElseThrow(()->new RuntimeException("Author not found"));
        book.setAuthor(author);
        bookRepository.save(book);
        author.getBooks().add(book);
        authorRepository.save(author);
    }

    @Transactional
    public void allBooks(){
        bookRepository.findAll().forEach(System.out::println);
    }

    @Transactional
    public void retrieveBookById(Long id){
        bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
    }

    @Transactional
    public void retrieveBookByAuthorId(Long authorId){
        Author author=authorRepository.findById(authorId).orElseThrow(()->new RuntimeException("Author not found"));
        List<Book> books=bookRepository.findByAuthor(author);
        System.out.println(books);
    }

    @Transactional
    public void updateAuthorForBook(Long id, Long authorId){
        Author author=authorRepository.findById(authorId).orElseThrow(()->new RuntimeException("Author not found"));
        Book book=bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
        book.setAuthor(author);
        bookRepository.save(book);
    }
    @Transactional
    public void updateTitleForBook(Long id, String title){
        Book book=bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
        book.setTitle(title);
        bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(Long id){
        Book book=bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
        book.getAuthor().getBooks().remove(book);
        bookRepository.deleteById(id);
    }

    @Transactional
    public void findBooksByTitle(String title){
        List<Book> books=bookRepository.findByTitle(title);
        System.out.println(books);
    }

    @Transactional
    public void findBooksPublishDate(LocalDate date){
        List<Book> books=bookRepository.findByPublishDateAfter(date);
        System.out.println(books);
    }
}
