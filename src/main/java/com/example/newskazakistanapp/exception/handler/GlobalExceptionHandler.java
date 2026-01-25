package com.example.newskazakistanapp.exception.handler;

import com.example.newskazakistanapp.exception.AboutUsNotFoundException;
import com.example.newskazakistanapp.exception.AstronavtikaNotFoundException;
import com.example.newskazakistanapp.exception.NewsNotFoundException;
import com.example.newskazakistanapp.model.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @ExceptionHandler(AboutUsNotFoundException.class)
    public ResponseEntity<ErrorDto> handleAboutUsNotFound(AboutUsNotFoundException ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(AstronavtikaNotFoundException.class)
    public ResponseEntity<ErrorDto> handleAstronavtikaNotFound(AstronavtikaNotFoundException ex) {
        ErrorDto error = new ErrorDto(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

}