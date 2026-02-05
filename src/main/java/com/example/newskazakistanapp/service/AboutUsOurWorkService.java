package com.example.newskazakistanapp.service;

import com.example.newskazakistanapp.model.request.AboutUsOurWorkRequest;
import com.example.newskazakistanapp.model.response.AboutUsOurWorkResponse;

import java.util.List;

public interface AboutUsOurWorkService {
    List<AboutUsOurWorkResponse> getAll();
    AboutUsOurWorkResponse getById(Long id);
    AboutUsOurWorkResponse create(AboutUsOurWorkRequest request);
    AboutUsOurWorkResponse update(Long id, AboutUsOurWorkRequest request);
    void delete(Long id);
}