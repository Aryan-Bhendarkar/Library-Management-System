package com.library.config;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepo;
    private final BookRepository   bookRepo;

    public DataInitializer(AuthorRepository authorRepo, BookRepository bookRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo   = bookRepo;
    }

    @Override
    public void run(String... args) {
        if (authorRepo.count() > 0) return;   // Already seeded

        // ── 10 Authors ─────────────────────────────────────
        Author a1  = authorRepo.save(new Author("J.K. Rowling",         "jkrowling@mail.com",     "UK",        1965));
        Author a2  = authorRepo.save(new Author("George R.R. Martin",   "grrmartin@mail.com",     "USA",       1948));
        Author a3  = authorRepo.save(new Author("Haruki Murakami",      "murakami@mail.com",      "Japan",     1949));
        Author a4  = authorRepo.save(new Author("Chimamanda Adichie",   "adichie@mail.com",       "Nigeria",   1977));
        Author a5  = authorRepo.save(new Author("Paulo Coelho",         "coelho@mail.com",        "Brazil",    1947));
        Author a6  = authorRepo.save(new Author("Gabriel Garcia Marquez","ggmarquez@mail.com",    "Colombia",  1927));
        Author a7  = authorRepo.save(new Author("Toni Morrison",        "tmorrison@mail.com",     "USA",       1931));
        Author a8  = authorRepo.save(new Author("Salman Rushdie",       "srushdie@mail.com",      "India",     1947));
        Author a9  = authorRepo.save(new Author("Khaled Hosseini",      "khosseini@mail.com",     "Afghanistan",1965));
        Author a10 = authorRepo.save(new Author("Isabel Allende",       "iallende@mail.com",      "Chile",     1942));

        // ── 10 Books ────────────────────────────────────────
        bookRepo.saveAll(List.of(
            new Book("Harry Potter and the Sorcerer's Stone", "Fantasy",         1997, 12.99, a1),
            new Book("A Game of Thrones",                     "Fantasy",         1996, 14.99, a2),
            new Book("Norwegian Wood",                        "Literary Fiction",1987,  9.99, a3),
            new Book("Purple Hibiscus",                       "Literary Fiction",2003, 10.49, a4),
            new Book("The Alchemist",                         "Fiction",         1988,  8.99, a5),
            new Book("One Hundred Years of Solitude",         "Magical Realism", 1967, 11.99, a6),
            new Book("Beloved",                               "Historical Fiction",1987,10.99, a7),
            new Book("Midnight's Children",                   "Historical Fiction",1981,13.49, a8),
            new Book("The Kite Runner",                       "Drama",           2003,  9.49, a9),
            new Book("The House of the Spirits",              "Magical Realism", 1982, 11.49, a10)
        ));

        System.out.println("==> Database seeded: 10 authors, 10 books.");
    }
}
