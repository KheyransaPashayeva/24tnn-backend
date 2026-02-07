package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.AboutUsOurWorkRequest;
import com.example.news24tnnapp.model.response.AboutUsOurWorkResponse;

import java.util.List;

public interface AboutUsOurWorkService {
    List<AboutUsOurWorkResponse> getAll();
    AboutUsOurWorkResponse getById(Long id);
    AboutUsOurWorkResponse create(AboutUsOurWorkRequest request);
    AboutUsOurWorkResponse update(Long id, AboutUsOurWorkRequest request);
    void delete(Long id);
}