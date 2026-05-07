package com.libraryManagement.Backend.Practice.project.repository;

import com.libraryManagement.Backend.Practice.project.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
