
package com.example.newskazakistanapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AboutUsParticipantNotFoundException extends RuntimeException {
    public AboutUsParticipantNotFoundException(Long id) {
        super("AboutUs participant not found with id: " + id);
    }
}
