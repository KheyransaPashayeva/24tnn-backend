//package com.example.newskazakistanapp.service;
//
//import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
//import com.example.newskazakistanapp.model.response.AboutUsResponse;
//import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
//
//import java.util.List;
//
//public interface AstronavtikaService {
//    List<AstronavtikaResponse> getAll();
//
//    AstronavtikaResponse getById(Long id);
//
//    AstronavtikaResponse create(AstronavtikaRequest request);
//
//    AstronavtikaResponse update(Long id,AstronavtikaRequest request);
//
//    void delete(Long id);
//
//}
package com.example.newskazakistanapp.service;

import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
import com.example.newskazakistanapp.model.response.AboutUsResponse;
import com.example.newskazakistanapp.model.response.AstronavtikaResponse;

import java.util.List;

public interface AstronavtikaService {
    List<AstronavtikaResponse> getAll();

    AstronavtikaResponse getById(Long id);

    AstronavtikaResponse create(AstronavtikaRequest request);

    AstronavtikaResponse update(Long id,AstronavtikaRequest request);

    void delete(Long id);

}