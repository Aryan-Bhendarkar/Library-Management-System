package com.library.controller;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService   bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService   = bookService;
        this.authorService = authorService;
    }

    // ── LIST all books (uses inner-join DTO query) ───────────────────────────
    @GetMapping
    public String list(Model model) {
        model.addAttribute("bookDTOs",  bookService.findAllBooksWithAuthorInfo());
        model.addAttribute("pageTitle", "All Books");
        return "books/list";
    }

    // ── SHOW add form ────────────────────────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book",      new Book());
        model.addAttribute("authors",   authorService.findAll());
        model.addAttribute("pageTitle", "Add New Book");
        return "books/add";
    }

    // ── PROCESS add form ─────────────────────────────────────────────────────
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("book") Book book,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors",   authorService.findAll());
            model.addAttribute("pageTitle", "Add New Book");
            return "books/add";
        }
        try {
            bookService.save(book);
            redirectAttrs.addFlashAttribute("successMsg",
                "Book '" + book.getTitle() + "' added successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("authors",  authorService.findAll());
            model.addAttribute("pageTitle","Add New Book");
            return "books/add";
        }
    }

    // ── SHOW edit form ───────────────────────────────────────────────────────
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        return bookService.findById(id)
            .map(book -> {
                model.addAttribute("book",      book);
                model.addAttribute("authors",   authorService.findAll());
                model.addAttribute("pageTitle", "Edit Book");
                return "books/edit";
            })
            .orElseGet(() -> {
                redirectAttrs.addFlashAttribute("errorMsg",
                    "Book with id " + id + " not found.");
                return "redirect:/books";
            });
    }

    // ── PROCESS edit form ────────────────────────────────────────────────────
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors",   authorService.findAll());
            model.addAttribute("pageTitle", "Edit Book");
            return "books/edit";
        }
        try {
            bookService.update(id, book);
            redirectAttrs.addFlashAttribute("successMsg",
                "Book updated successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("authors",  authorService.findAll());
            model.addAttribute("pageTitle","Edit Book");
            return "books/edit";
        }
    }
}
