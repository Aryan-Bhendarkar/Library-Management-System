package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        author = authorRepository.save(
            new Author("Test Author", "test@example.com", "India", 1980));
    }

    @Test
    void shouldSaveAndFindBook() {
        Book book = bookRepository.save(
            new Book("Test Book", "Fiction", 2020, 9.99, author));
        assertThat(book.getId()).isNotNull();
        assertThat(bookRepository.findById(book.getId())).isPresent();
    }

    @Test
    void shouldFindBooksByAuthorId() {
        bookRepository.save(new Book("Book One", "Drama",   2020, 9.99,  author));
        bookRepository.save(new Book("Book Two", "Fantasy", 2021, 11.99, author));

        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(2);
    }

    @Test
    void shouldFindBooksByGenre() {
        bookRepository.save(new Book("Drama Book", "Drama", 2020, 9.99, author));
        bookRepository.save(new Book("Other Book", "Sci-Fi",2020, 9.99, author));

        List<Book> dramaBooks = bookRepository.findByGenreIgnoreCase("drama");
        assertThat(dramaBooks).hasSize(1);
        assertThat(dramaBooks.get(0).getTitle()).isEqualTo("Drama Book");
    }

    @Test
    void shouldReturnBookAuthorDTOsViaInnerJoin() {
        bookRepository.save(new Book("Inner Join Book", "Mystery", 2019, 13.99, author));

        List<BookAuthorDTO> dtos = bookRepository.findAllBooksWithAuthorInfo();
        assertThat(dtos).isNotEmpty();
        assertThat(dtos.get(0).getAuthorName()).isEqualTo("Test Author");
        assertThat(dtos.get(0).getTitle()).isEqualTo("Inner Join Book");
    }

    @Test
    void shouldDeleteBook() {
        Book book = bookRepository.save(
            new Book("Delete Me", "Horror", 2020, 8.99, author));
        bookRepository.deleteById(book.getId());
        assertThat(bookRepository.findById(book.getId())).isEmpty();
    }
}
