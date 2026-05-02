package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author save(Author author) {
        // Guard: duplicate email
        if (authorRepository.existsByEmail(author.getEmail())) {
            throw new IllegalArgumentException(
                "An author with email '" + author.getEmail() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, Author updated) {
        Author existing = authorRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Author not found: " + id));

        // If email changed, check uniqueness
        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail())
                && authorRepository.existsByEmail(updated.getEmail())) {
            throw new IllegalArgumentException(
                "Email '" + updated.getEmail() + "' is already in use by another author.");
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setCountry(updated.getCountry());
        existing.setBirthYear(updated.getBirthYear());
        return authorRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return authorRepository.existsByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean emailExistsForOther(String email, Long excludeId) {
        return authorRepository.findByEmail(email)
            .map(a -> !a.getId().equals(excludeId))
            .orElse(false);
    }
}
