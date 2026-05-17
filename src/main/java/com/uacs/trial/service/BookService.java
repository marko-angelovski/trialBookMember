package com.uacs.trial.service;

import com.uacs.trial.entity.Book;
import com.uacs.trial.exceptions.NotFoundException;
import com.uacs.trial.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(()->new NotFoundException("Book with id " + id + " was not found!"));
    }

    public Book createBook(Book book){
        return bookRepository.save(book);
    }
    public void deleteBook(Long id){
        if(!bookRepository.existsById(id)){
            throw new NotFoundException("Book with id " + id + " was not found!");
        }
        bookRepository.deleteById(id);
    }



}
