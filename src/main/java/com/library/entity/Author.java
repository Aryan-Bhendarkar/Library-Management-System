package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 80)
    private String country;

    @Min(value = 1800, message = "Birth year must be after 1800")
    @Max(value = 2005, message = "Birth year must be before 2005")
    @Column(name = "birth_year")
    private Integer birthYear;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL,
               orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();

    // ── Constructors ──────────────────────────────────────
    public Author() {}

    public Author(String name, String email, String country, Integer birthYear) {
        this.name      = name;
        this.email     = email;
        this.country   = country;
        this.birthYear = birthYear;
    }

    // ── Getters & Setters ─────────────────────────────────
    public Long    getId()        { return id; }
    public void    setId(Long id) { this.id = id; }

    public String  getName()            { return name; }
    public void    setName(String name) { this.name = name; }

    public String  getEmail()             { return email; }
    public void    setEmail(String email) { this.email = email; }

    public String  getCountry()               { return country; }
    public void    setCountry(String country) { this.country = country; }

    public Integer getBirthYear()                  { return birthYear; }
    public void    setBirthYear(Integer birthYear) { this.birthYear = birthYear; }

    public List<Book> getBooks()              { return books; }
    public void       setBooks(List<Book> b)  { this.books = b; }

    @Override
    public String toString() {
        return "Author{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
