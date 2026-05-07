package com.libraryManagement.Backend.Practice.project.service;


import com.libraryManagement.Backend.Practice.project.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookService {

    List<Book> findAllBooks();

    Book findBookById(Long id);

    Book findBookByBookName(String bookName);

    List<Book> findAllBooksByAuthor(String author);

    List<Book> findAllBooksByAuthorAndBookName(String author, String bookName);

    Book createBook(Book book);

    Book updateBook(Book book);

    void deleteBookById(Long id);



}