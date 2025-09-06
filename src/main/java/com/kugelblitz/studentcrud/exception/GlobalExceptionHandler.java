package com.kugelblitz.studentcrud.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
@RestControllerAdvice
public class GlobalExceptionHandler  {
    @ExceptionHandler(IdNotFoundException.class)
    public String handleIdNotFoundException(IdNotFoundException exp) {
        return "Not Found: " + exp.getMessage();
    }

}
