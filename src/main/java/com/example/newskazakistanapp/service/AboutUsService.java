//package com.example.newskazakistanapp.service;
//
//import com.example.newskazakistanapp.model.request.AboutUsRequest;
//import com.example.newskazakistanapp.model.response.AboutUsResponse;
//
//import java.util.List;
//
//public interface AboutUsService {
//
//    List<AboutUsResponse> getAll();
//    AboutUsResponse getById(Long id);
//    AboutUsResponse create(AboutUsRequest request);
//    AboutUsResponse update(Long id,AboutUsRequest request);
//    void delete(Long id);
//}
package com.example.newskazakistanapp.service;

import com.example.newskazakistanapp.model.request.AboutUsRequest;
import com.example.newskazakistanapp.model.response.AboutUsResponse;

import java.util.List;

public interface AboutUsService {

    /** Səhifənin ən yuxarısındakı başlıq, əsas mətn və böyük şəkil üçün (GET /api/v1/about-us/info) */
    AboutUsResponse getInfo();

    List<AboutUsResponse> getAll();
    AboutUsResponse getById(Long id);
    AboutUsResponse create(AboutUsRequest request);
    AboutUsResponse update(Long id, AboutUsRequest request);
    void delete(Long id);
}