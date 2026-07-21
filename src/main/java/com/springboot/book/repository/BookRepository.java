package com.springboot.book.repository;

import com.springboot.book.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

//    @Query("""
//            SELECT b FROM Book b where b.ISBN = :isbn
//            """)
    Optional<Book> findByISBN(String isbn);
    //Optionally can also leave query to use as derived method
}
