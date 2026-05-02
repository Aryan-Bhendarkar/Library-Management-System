package com.library.repository;

import com.library.entity.Author;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
            new Author("Test Author", "test@example.com", "India", 1980));
    }

    @Test
    void shouldFindAuthorByEmail() {
        Optional<Author> result = authorRepository.findByEmail("test@example.com");
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test Author");
    }

    @Test
    void shouldReturnEmptyWhenEmailNotFound() {
        Optional<Author> result = authorRepository.findByEmail("notfound@example.com");
        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnTrueWhenEmailExists() {
        boolean exists = authorRepository.existsByEmail("test@example.com");
        assertThat(exists).isTrue();
    }

    @Test
    void shouldReturnFalseWhenEmailDoesNotExist() {
        boolean exists = authorRepository.existsByEmail("nobody@example.com");
        assertThat(exists).isFalse();
    }

    @Test
    void shouldFindAuthorsByCountry() {
        authorRepository.save(new Author("Author Two", "two@example.com", "India", 1990));
        authorRepository.save(new Author("Author Three", "three@example.com", "USA", 1975));

        List<Author> indianAuthors = authorRepository.findByCountryIgnoreCase("india");
        assertThat(indianAuthors).hasSize(2);
    }

    @Test
    void shouldSaveAndRetrieveAuthor() {
        Author author = new Author("New Author", "new@example.com", "UK", 1970);
        Author saved  = authorRepository.save(author);
        assertThat(saved.getId()).isNotNull();
        assertThat(authorRepository.findById(saved.getId())).isPresent();
    }

    @Test
    void shouldDeleteAuthor() {
        authorRepository.deleteById(savedAuthor.getId());
        assertThat(authorRepository.findById(savedAuthor.getId())).isEmpty();
    }

    @Test
    void shouldFindAllAuthors() {
        authorRepository.save(new Author("Another", "another@example.com", "France", 1965));
        List<Author> all = authorRepository.findAll();
        assertThat(all).hasSizeGreaterThanOrEqualTo(2);
    }
}
