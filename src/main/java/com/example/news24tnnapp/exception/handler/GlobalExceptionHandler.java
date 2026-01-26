package com.example.news24tnnapp.exception.handler;

import com.example.news24tnnapp.exception.CategoryNotFoundException;
import com.example.news24tnnapp.exception.NewsNotFoundException;
import com.example.news24tnnapp.exception.ProductNotFoundException;
import com.example.news24tnnapp.exception.UserNotFoundException;
import com.example.news24tnnapp.model.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice // Bütün Controller-lərdən gələn xətaları dinləyir
public class GlobalExceptionHandler {

    // 1. Xüsusi olaraq Xəbər Tapılmayanda (404)
    @ExceptionHandler(NewsNotFoundException.class)
    public ResponseEntity<ErrorDto> handleNewsNotFound(NewsNotFoundException ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.NOT_FOUND.value(), // 404
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error);
    }
    @ExceptionHandler(CannotCreateTransactionException.class)
    public ResponseEntity<ErrorDto> handleCategoryNotFound(CategoryNotFoundException ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.NOT_FOUND.value(), // 404
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleCategoryNotFound(UserNotFoundException ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.NOT_FOUND.value(), // 404
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductNotFound(ProductNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    // 2. Ümumi Gözlənilməz Xətalar üçün (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleGeneralException(Exception ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.INTERNAL_SERVER_ERROR.value(), // 500
                "Sistemdə gözlənilməz xəta baş verdi: " +
                        ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}