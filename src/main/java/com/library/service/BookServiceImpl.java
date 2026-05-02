package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository   bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository,
                           AuthorRepository authorRepository) {
        this.bookRepository   = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        // Validate author exists
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new IllegalArgumentException("A valid author must be selected.");
        }
        Author author = authorRepository.findById(book.getAuthor().getId())
            .orElseThrow(() -> new IllegalArgumentException("Author not found."));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, Book updated) {
        Book existing = bookRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));

        Author author = authorRepository.findById(updated.getAuthor().getId())
            .orElseThrow(() -> new IllegalArgumentException("Author not found."));

        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublishYear(updated.getPublishYear());
        existing.setPrice(updated.getPrice());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> findAllBooksWithAuthorInfo() {
        return bookRepository.findAllBooksWithAuthorInfo();
    }
}
