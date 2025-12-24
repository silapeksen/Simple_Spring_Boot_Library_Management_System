package com.example.library.Repository;

import com.example.library.Entity.Book;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
	
	public Optional<Book> findByTitle(String title);
}
