package com.example.BookApplication.service;

import com.example.BookApplication.entity.Book;
import com.example.BookApplication.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    //feild injuction
    @Autowired
    BookRepository bookRepository;

    public Book addBook(Book book) {
       return  bookRepository.save(book);
    }

    public Book getBookbyName(String name) {
        return bookRepository.findBooksByTitle(name);

    }
    //if you upate using save  if it present it will change otherwise create new one
    // ,if you update with id it will always update
    public Book updateBook(Book book) {
        return  bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
}
