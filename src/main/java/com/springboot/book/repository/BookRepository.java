package com.springboot.book.repository;

import com.springboot.book.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {


    @Query("""
            SELECT b FROM Book b WHERE b.id = :id and b.isActive = true
            """)
    Optional<Book> fetchById(long id);

    @Query("""
            SELECT b FROM Book b WHERE b.isActive = true
            """)
    Page<Book> fetchAll(Pageable pageable);

    @Query("""
            SELECT b FROM Book b WHERE b.ISBN = :isbn and b.isActive = true
            """)
    Optional<Book> fetchByISBN(String isbn);
}
