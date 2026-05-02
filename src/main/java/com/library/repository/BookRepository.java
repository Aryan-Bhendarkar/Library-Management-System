package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // All books by a specific author id
    List<Book> findByAuthorId(Long authorId);

    // All books in a genre
    List<Book> findByGenreIgnoreCase(String genre);

    // ── Custom INNER JOIN query ────────────────────────────────────────────
    // Returns DTO projection joining Book and Author tables
    @Query("SELECT new com.library.dto.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishYear, b.price, " +
           "a.name, a.country) " +
           "FROM Book b INNER JOIN b.author a " +
           "ORDER BY a.name, b.title")
    List<BookAuthorDTO> findAllBooksWithAuthorInfo();

    // Books published after a given year (with author info via join)
    @Query("SELECT b FROM Book b INNER JOIN FETCH b.author a " +
           "WHERE b.publishYear >= :year ORDER BY b.publishYear")
    List<Book> findBooksPublishedFrom(@Param("year") int year);
}
