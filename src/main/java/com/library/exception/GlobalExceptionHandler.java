package com.library.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Catches database-level integrity violations (e.g. duplicate unique key).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrityViolation(
            DataIntegrityViolationException ex, Model model) {
        model.addAttribute("errorTitle",   "Data Integrity Error");
        model.addAttribute("errorMessage",
            "A database constraint was violated. " +
            "This may be caused by a duplicate email or missing required field. " +
            "Details: " + ex.getMostSpecificCause().getMessage());
        return "error";
    }

    /**
     * Generic catch-all handler.
     */
    @ExceptionHandler(Exception.class)
    public String handleGeneral(Exception ex, Model model) {
        model.addAttribute("errorTitle",   "Unexpected Error");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
