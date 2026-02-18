package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.AboutUsOurWorkEntity;
import com.example.news24tnnapp.dao.repository.AboutUsOurWorkRepository;
import com.example.news24tnnapp.exception.AboutUsOurWorkNotFoundException;
import com.example.news24tnnapp.model.request.AboutUsOurWorkRequest;
import com.example.news24tnnapp.model.response.AboutUsOurWorkResponse;
import com.example.news24tnnapp.service.AboutUsOurWorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AboutUsOurWorkServiceImpl implements AboutUsOurWorkService {

    private final AboutUsOurWorkRepository repository;

    private AboutUsOurWorkResponse toResponse(AboutUsOurWorkEntity e) {
        AboutUsOurWorkResponse r = new AboutUsOurWorkResponse();
        r.setId(e.getId());
        r.setTitle(e.getTitle());
        r.setDescription(e.getDescription());
        r.setImageUrl(e.getImageUrl());
        r.setSortOrder(e.getSortOrder());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    @Override
    public List<AboutUsOurWorkResponse> getAll() {
        return repository.findAllByOrderBySortOrderAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AboutUsOurWorkResponse getById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new AboutUsOurWorkNotFoundException(id));
    }

    @Override
    public AboutUsOurWorkResponse create(AboutUsOurWorkRequest request) {
        AboutUsOurWorkEntity e = new AboutUsOurWorkEntity();
        e.setTitle(request.getTitle());
        e.setDescription(request.getDescription());
        e.setImageUrl(request.getImageUrl());
        e.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        return toResponse(repository.save(e));
    }

    @Override
    public AboutUsOurWorkResponse update(Long id, AboutUsOurWorkRequest request) {
        AboutUsOurWorkEntity e = repository.findById(id)
                .orElseThrow(() -> new AboutUsOurWorkNotFoundException(id));

        if (request.getTitle() != null) e.setTitle(request.getTitle());
        if (request.getDescription() != null) e.setDescription(request.getDescription());
        if (request.getImageUrl() != null) e.setImageUrl(request.getImageUrl());
        if (request.getSortOrder() != null) e.setSortOrder(request.getSortOrder());

        return toResponse(repository.save(e));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new AboutUsOurWorkNotFoundException(id);
        repository.deleteById(id);
    }
}