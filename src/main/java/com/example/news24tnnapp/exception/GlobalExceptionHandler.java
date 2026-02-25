package com.example.news24tnnapp.exception;

import com.example.news24tnnapp.model.dto.ErrorDto;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::formatFieldError)
                .collect(Collectors.joining("; "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorDto(HttpStatus.BAD_REQUEST.value(), message, LocalDateTime.now()));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorDto> handleResponseStatus(ResponseStatusException ex) {
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());
        String message = ex.getReason() != null ? ex.getReason() : ex.getMessage();
        return ResponseEntity.status(status)
                .body(new ErrorDto(status.value(), message, LocalDateTime.now()));
    }

    @ExceptionHandler({
            CategoryNotFoundException.class,
            ProductNotFoundException.class,
            PartnerNotFoundException.class
    })
    public ResponseEntity<ErrorDto> handleNotFound(RuntimeException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        String message = ex.getMessage() != null ? ex.getMessage() : "Not found";
        return ResponseEntity.status(status)
                .body(new ErrorDto(status.value(), message, LocalDateTime.now()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleAny(Exception ex) {
        HttpStatus status = resolveStatus(ex);
        String message = ex.getMessage() != null ? ex.getMessage() : "Unexpected error";
        return ResponseEntity.status(status)
                .body(new ErrorDto(status.value(), message, LocalDateTime.now()));
    }

    private HttpStatus resolveStatus(Exception ex) {
        ResponseStatus responseStatus = AnnotatedElementUtils.findMergedAnnotation(ex.getClass(), ResponseStatus.class);
        if (responseStatus != null) {
            HttpStatus status = responseStatus.code();
            if (status != HttpStatus.INTERNAL_SERVER_ERROR) {
                return status;
            }
            // some codebases use `value()` instead of `code()`
            if (responseStatus.value() != HttpStatus.INTERNAL_SERVER_ERROR) {
                return responseStatus.value();
            }
        }
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    private String formatFieldError(FieldError fe) {
        if (fe.getDefaultMessage() == null) return fe.getField();
        return fe.getField() + ": " + fe.getDefaultMessage();
    }
}

