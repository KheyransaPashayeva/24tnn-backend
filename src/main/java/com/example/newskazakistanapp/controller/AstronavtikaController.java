//package com.example.newskazakistanapp.controller;
//
//import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
//import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
//import com.example.newskazakistanapp.service.AstronavtikaService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/v1/astronavtika")
//@RequiredArgsConstructor
//public class AstronavtikaController {
//
//    private final AstronavtikaService service;
//
//    @GetMapping
//    public ResponseEntity<List<AstronavtikaResponse>> getAll() {
//        return ResponseEntity.ok(service.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<AstronavtikaResponse> getById(@PathVariable Long id) {
//        return ResponseEntity.ok(service.getById(id));
//    }
//
//    @PostMapping
//    public ResponseEntity<AstronavtikaResponse> create(@RequestBody AstronavtikaRequest request) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<AstronavtikaResponse> update(
//            @PathVariable Long id,
//            @RequestBody AstronavtikaRequest request
//    ) {
//        return ResponseEntity.ok(service.update(id, request));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}

package com.example.newskazakistanapp.controller;

import com.example.newskazakistanapp.model.response.NewsResponse;
import com.example.newskazakistanapp.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/astronavtika")
@RequiredArgsConstructor
public class AstronavtikaController {


    private final NewsService newsService;

    /** Son kosmik xəbərlər – xeberdən gəlir: şəkil, title, description (üç dilli) */
    @GetMapping("/latest-news")
    public ResponseEntity<List<NewsResponse>> getLatestSpaceNews() {
        return ResponseEntity.ok(newsService.getLatestSpaceNews());
    }

    /** Kosmik faktlar bölməsi üçün API */
    @GetMapping("/facts")
    public ResponseEntity<List<NewsResponse>> getSpaceFacts() {
        return ResponseEntity.ok(newsService.getSpaceFacts());
    }
}
