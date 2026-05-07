package com.libraryManagement.Backend.Practice.project.service.impl;


import com.libraryManagement.Backend.Practice.project.entity.Book;
import com.libraryManagement.Backend.Practice.project.repository.BookRepository;
import com.libraryManagement.Backend.Practice.project.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository book_repository;


    @Override
    public List<Book> findAllBooks() {
        return book_repository.findAll();
    }

    @Override
    public Book findBookById(Long id) {
        return book_repository.findById(id).orElse(null);
    }

    @Override
    public Book findBookByBookName(String bookName) {
        return null;
    }

    @Override
    public List<Book> findAllBooksByAuthor(String author) {
        return List.of();
    }

    @Override
    public List<Book> findAllBooksByAuthorAndBookName(String author, String bookName) {
        return List.of();
    }

    @Override
    public Book createBook(Book book) {
        return null;
    }

    @Override
    public Book updateBook(Book book) {
        return null;
    }

    @Override
    public void deleteBookById(Long id) {

    }
}