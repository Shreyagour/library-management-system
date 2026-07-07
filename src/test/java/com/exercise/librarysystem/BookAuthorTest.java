package com.exercise.librarysystem;

import com.exercise.librarysystem.service.AuthorService;
import com.exercise.librarysystem.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class BookAuthorTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    @Test
    public void createAuthorTest(){
        authorService.createAuthor("Sangeeta Gour");
    }
    @Test
    public void createBookTest(){
        bookService.createBook("Learning Science",LocalDate.now(),4L);
    }

    @Test
    public void allBooksTest(){
        bookService.allBooks();
    }

    @Test
    public void findBookByIdTest(){
        bookService.retrieveBookById(1L);
    }
    @Test
    public void findBookByAuthorTest(){
        bookService.retrieveBookByAuthorId(1L);
    }

    @Test
    public void updateBookTest(){
        bookService.updateAuthorForBook(1L,2L);
    }
    @Test
    public void updateBookByTitleTest(){
        bookService.updateTitleForBook(1L,"Learning Science");
    }

    @Test
    public void deleteAuthorTest(){
        authorService.deleteAuthor(1L);
    }

    @Test
    public void deleteBookTest(){
        bookService.deleteBook(1L);
    }

    @Test
    public void findBooksByTitleTest(){
        bookService.findBooksByTitle("Learning Science");
    }

    @Test
    public void findBooksByPublishDateTest(){
        bookService.findBooksPublishDate(LocalDate.of(2024, 1, 1));
    }

    @Test
    public void findAuthorsByNameTest(){
        authorService.findAuthorByName("Sangeeta Gour");
    }
}
