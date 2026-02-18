package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.AboutUsParticipantEntity;
import com.example.news24tnnapp.dao.repository.AboutUsParticipantRepository;
import com.example.news24tnnapp.exception.AboutUsParticipantNotFoundException;
import com.example.news24tnnapp.model.request.AboutUsParticipantRequest;
import com.example.news24tnnapp.model.response.AboutUsParticipantResponse;
import com.example.news24tnnapp.service.AboutUsParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AboutUsParticipantServiceImpl implements AboutUsParticipantService {

    private final AboutUsParticipantRepository repository;

    private AboutUsParticipantResponse toResponse(AboutUsParticipantEntity e) {
        AboutUsParticipantResponse r = new AboutUsParticipantResponse();
        r.setId(e.getId());
        r.setName(e.getName());
        r.setImageUrl(e.getImageUrl());
        r.setSortOrder(e.getSortOrder());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    @Override
    public List<AboutUsParticipantResponse> getAll() {
        return repository.findAllByOrderBySortOrderAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AboutUsParticipantResponse getById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new AboutUsParticipantNotFoundException(id));
    }

    @Override
    public AboutUsParticipantResponse create(AboutUsParticipantRequest request) {
        AboutUsParticipantEntity e = new AboutUsParticipantEntity();
        e.setName(request.getName());
        e.setImageUrl(request.getImageUrl());
        e.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        return toResponse(repository.save(e));
    }

    @Override
    public AboutUsParticipantResponse update(Long id, AboutUsParticipantRequest request) {
        AboutUsParticipantEntity e = repository.findById(id)
                .orElseThrow(() -> new AboutUsParticipantNotFoundException(id));

        if (request.getName() != null) e.setName(request.getName());
        if (request.getImageUrl() != null) e.setImageUrl(request.getImageUrl());
        if (request.getSortOrder() != null) e.setSortOrder(request.getSortOrder());
        return toResponse(repository.save(e));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new AboutUsParticipantNotFoundException(id);
        repository.deleteById(id);
    }
}