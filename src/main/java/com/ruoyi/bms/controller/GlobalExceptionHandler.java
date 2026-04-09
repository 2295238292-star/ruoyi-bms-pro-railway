package com.ruoyi.bms.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public String handleNotFound(NoSuchElementException exception, Model model) {
        model.addAttribute("errorTitle", "数据不存在");
        model.addAttribute("errorMessage", exception.getMessage());
        return "error";
    }
}
