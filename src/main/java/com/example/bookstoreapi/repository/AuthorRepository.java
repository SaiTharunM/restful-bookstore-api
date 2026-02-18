package com.example.bookstoreapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstoreapi.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
