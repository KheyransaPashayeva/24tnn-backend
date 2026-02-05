//package com.example.newskazakistanapp.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.ResponseStatus;
//
//@ResponseStatus(HttpStatus.NOT_FOUND)
//public class AstronavtikaNotFoundException extends RuntimeException {
//    public AstronavtikaNotFoundException(Long id) {
//        super("Astronavtika not found with id: " + id);
//    }
//}
package com.example.newskazakistanapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AstronavtikaNotFoundException extends RuntimeException {
    public AstronavtikaNotFoundException(Long id) {
        super("Astronavtika not found with id: " + id);
    }
}