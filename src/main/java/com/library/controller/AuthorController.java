package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // ── LIST all authors ────────────────────────────────────────────────────
    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("pageTitle", "All Authors");
        return "authors/list";
    }

    // ── SHOW add form ───────────────────────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/add";
    }

    // ── PROCESS add form ────────────────────────────────────────────────────
    @PostMapping("/add")
    public String addAuthor(@Valid @ModelAttribute("author") Author author,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttrs) {
        // Check for validation errors
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/add";
        }
        try {
            authorService.save(author);
            redirectAttrs.addFlashAttribute("successMsg",
                "Author '" + author.getName() + "' added successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/add";
        }
    }

    // ── SHOW edit form ──────────────────────────────────────────────────────
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id,
                               Model model,
                               RedirectAttributes redirectAttrs) {
        return authorService.findById(id)
            .map(author -> {
                model.addAttribute("author", author);
                model.addAttribute("pageTitle", "Edit Author");
                return "authors/edit";
            })
            .orElseGet(() -> {
                redirectAttrs.addFlashAttribute("errorMsg",
                    "Author with id " + id + " not found.");
                return "redirect:/authors";
            });
    }

    // ── PROCESS edit form ───────────────────────────────────────────────────
    @PostMapping("/edit/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/edit";
        }
        try {
            authorService.update(id, author);
            redirectAttrs.addFlashAttribute("successMsg",
                "Author updated successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/edit";
        }
    }
}
