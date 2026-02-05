package com.example.newskazakistanapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AboutUsOurWorkNotFoundException extends RuntimeException {
    public AboutUsOurWorkNotFoundException(Long id) {
        super("AboutUs our work not found with id: " + id);
    }
}