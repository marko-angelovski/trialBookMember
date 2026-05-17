package com.uacs.trial.controller;

import com.uacs.trial.entity.Book;
import com.uacs.trial.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/api/books")
    public List<Book> getAllBooks(){

        return bookService.getAllBooks();

    }
    @GetMapping("/api/books/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }
    @PostMapping("/api/books")
    public Book createBook(@RequestBody Book book){
        return bookService.createBook(book);
    }
    @DeleteMapping("/api/books/{id}")
    void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }

}
