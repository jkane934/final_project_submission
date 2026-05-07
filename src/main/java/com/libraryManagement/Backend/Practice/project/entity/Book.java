package com.libraryManagement.Backend.Practice.project.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


    public class Book {
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private long id;
        private String bookName;
        private String bookAuthor;
        private String bookISBN;
        private String bookPublisher;
        private String bookDiscription;
        private String bookCatagory;
        private String bookStatus;
    }

