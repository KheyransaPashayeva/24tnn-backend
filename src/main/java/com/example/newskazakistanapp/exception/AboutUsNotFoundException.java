//package com.example.newskazakistanapp.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.ResponseStatus;
//
//// 404 qaytaracag
//@ResponseStatus(HttpStatus.NOT_FOUND)
//public class AboutUsNotFoundException extends RuntimeException {
//    public AboutUsNotFoundException(Long id) {
//        super("AboutUs not found with id: " + id);
//    }
//}
package com.example.newskazakistanapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 404 qaytaracag
@ResponseStatus(HttpStatus.NOT_FOUND)
public class AboutUsNotFoundException extends RuntimeException {
    public AboutUsNotFoundException(Long id) {
        super("AboutUs not found with id: " + id);
    }
    public AboutUsNotFoundException(String message) {
        super(message);
    }
}