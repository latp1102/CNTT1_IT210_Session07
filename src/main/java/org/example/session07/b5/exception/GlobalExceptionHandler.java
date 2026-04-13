package org.example.session07.b5.exception;

import org.example.session07.b5.model.Combo;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalStateException.class)
    public String handleUploadSize(IllegalStateException ex, Model model) {
        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("error", "File quá lớn");
        } else {
            model.addAttribute("error", "Lỗi hệ thống");
        }
        return "b5/error";
    }
}