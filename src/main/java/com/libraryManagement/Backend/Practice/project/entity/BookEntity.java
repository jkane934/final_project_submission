package com.libraryManagement.Backend.Practice.project.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String bookName;
    private String bookAuthor;
    private String bookISBN;
    private String bookPublisher;
    private String bookDescription;
    private String bookCategory;
    private String bookStatus;

}
