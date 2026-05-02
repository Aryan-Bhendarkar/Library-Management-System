package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 80)
    private String genre;

    @Min(value = 1000, message = "Publish year must be valid")
    @Column(name = "publish_year")
    private Integer publishYear;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
    private Double price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // ── Constructors ──────────────────────────────────────
    public Book() {}

    public Book(String title, String genre, Integer publishYear, Double price, Author author) {
        this.title       = title;
        this.genre       = genre;
        this.publishYear = publishYear;
        this.price       = price;
        this.author      = author;
    }

    // ── Getters & Setters ─────────────────────────────────
    public Long    getId()        { return id; }
    public void    setId(Long id) { this.id = id; }

    public String  getTitle()             { return title; }
    public void    setTitle(String title) { this.title = title; }

    public String  getGenre()             { return genre; }
    public void    setGenre(String genre) { this.genre = genre; }

    public Integer getPublishYear()                  { return publishYear; }
    public void    setPublishYear(Integer publishYear) { this.publishYear = publishYear; }

    public Double  getPrice()               { return price; }
    public void    setPrice(Double price)   { this.price = price; }

    public Author  getAuthor()              { return author; }
    public void    setAuthor(Author author) { this.author = author; }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "'}";
    }
}
