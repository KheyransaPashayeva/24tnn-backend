package com.example.newskazakistanapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Bu annotasiya xəta baş verəndə avtomatik 404 qaytarır
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NewsNotFoundException extends RuntimeException {
    public NewsNotFoundException(String message) {

        super(message);
    }
}
