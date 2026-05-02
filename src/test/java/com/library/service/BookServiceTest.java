package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book   book;

    @BeforeEach
    void setUp() {
        author = new Author("Test Author", "test@example.com", "India", 1980);
        author.setId(1L);

        book = new Book("Test Book", "Fiction", 2020, 9.99, author);
        book.setId(1L);
    }

    @Test
    void findAll_shouldReturnAllBooks() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book));
        List<Book> result = bookService.findAll();
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnBookWhenFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Optional<Book> result = bookService.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    void save_shouldSaveBookSuccessfully() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = bookService.save(book);
        assertThat(saved).isNotNull();
        verify(bookRepository).save(book);
    }

    @Test
    void save_shouldThrowWhenAuthorNotFound() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.save(book))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Author not found");
    }

    @Test
    void save_shouldThrowWhenAuthorIsNull() {
        book.setAuthor(null);
        assertThatThrownBy(() -> bookService.save(book))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("valid author");
    }

    @Test
    void update_shouldUpdateBookSuccessfully() {
        Book updatedBook = new Book("Updated Title", "Drama", 2021, 14.99, author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(1L, updatedBook);
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        assertThat(result.getGenre()).isEqualTo("Drama");
    }

    @Test
    void findAllBooksWithAuthorInfo_shouldReturnDTOList() {
        BookAuthorDTO dto = new BookAuthorDTO(
            1L, "Test Book", "Fiction", 2020, 9.99, "Test Author", "India");

        when(bookRepository.findAllBooksWithAuthorInfo()).thenReturn(Arrays.asList(dto));

        List<BookAuthorDTO> result = bookService.findAllBooksWithAuthorInfo();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("Test Author");
    }
}
