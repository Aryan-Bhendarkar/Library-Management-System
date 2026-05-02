package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Find author by email (useful for duplicate-check)
    Optional<Author> findByEmail(String email);

    // Find authors by country
    List<Author> findByCountryIgnoreCase(String country);

    // Check if email already exists (for validation)
    boolean existsByEmail(String email);

    // Custom JPQL – find authors who have written books in a given genre
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b " +
           "WHERE LOWER(b.genre) = LOWER(:genre)")
    List<Author> findAuthorsByBookGenre(@Param("genre") String genre);
}
