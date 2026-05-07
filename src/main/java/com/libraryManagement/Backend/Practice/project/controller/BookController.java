package com.libraryManagement.Backend.Practice.project.controller;


import com.libraryManagement.Backend.Practice.project.entity.Book;
import com.libraryManagement.Backend.Practice.project.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired

    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        return ResponseEntity.ok(bookService.createBook(book));
    }


    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.findAllBooks());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Book> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.findBookById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Book> updateStudent(@RequestBody Book book, @PathVariable Long id) {
        return ResponseEntity.ok(bookService.updateBook(book));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return ResponseEntity.ok("Student deleted successfully.");
    }




}
