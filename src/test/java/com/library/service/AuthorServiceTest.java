package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("Test Author", "test@example.com", "India", 1980);
        author.setId(1L);
    }

    @Test
    void findAll_shouldReturnAllAuthors() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author));
        List<Author> result = authorService.findAll();
        assertThat(result).hasSize(1);
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnAuthorWhenFound() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        Optional<Author> result = authorService.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test Author");
    }

    @Test
    void save_shouldSaveAuthorWhenEmailIsUnique() {
        when(authorRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(authorRepository.save(author)).thenReturn(author);

        Author saved = authorService.save(author);
        assertThat(saved).isNotNull();
        verify(authorRepository).save(author);
    }

    @Test
    void save_shouldThrowExceptionWhenEmailAlreadyExists() {
        when(authorRepository.existsByEmail("test@example.com")).thenReturn(true);

        assertThatThrownBy(() -> authorService.save(author))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");

        verify(authorRepository, never()).save(any());
    }

    @Test
    void update_shouldUpdateAuthorSuccessfully() {
        Author updated = new Author("Updated Name", "test@example.com", "UK", 1982);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.update(1L, updated);
        assertThat(result.getName()).isEqualTo("Updated Name");
        assertThat(result.getCountry()).isEqualTo("UK");
    }

    @Test
    void update_shouldThrowWhenAuthorNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.update(99L, author))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("not found");
    }

    @Test
    void deleteById_shouldCallRepositoryDelete() {
        doNothing().when(authorRepository).deleteById(1L);
        authorService.deleteById(1L);
        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    void emailExists_shouldReturnTrueWhenEmailExists() {
        when(authorRepository.existsByEmail("test@example.com")).thenReturn(true);
        assertThat(authorService.emailExists("test@example.com")).isTrue();
    }
}
