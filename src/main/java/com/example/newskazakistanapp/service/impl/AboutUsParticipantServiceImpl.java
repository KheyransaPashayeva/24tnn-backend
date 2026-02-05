package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.AboutUsParticipantEntity;
import com.example.newskazakistanapp.dao.repository.AboutUsParticipantRepository;
import com.example.newskazakistanapp.exception.AboutUsParticipantNotFoundException;
import com.example.newskazakistanapp.model.request.AboutUsParticipantRequest;
import com.example.newskazakistanapp.model.response.AboutUsParticipantResponse;
import com.example.newskazakistanapp.service.AboutUsParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AboutUsParticipantServiceImpl implements AboutUsParticipantService {

    private final AboutUsParticipantRepository repository;

    private static String getOrNull(Map<String, String> map, String key) {
        return map != null ? map.get(key) : null;
    }

    private static Map<String, String> nameMap(AboutUsParticipantEntity e) {
        Map<String, String> m = new HashMap<>();
        m.put("az", e.getNameAz());
        m.put("en", e.getNameEn());
        m.put("uz", e.getNameUz());
        return m;
    }

    private AboutUsParticipantResponse toResponse(AboutUsParticipantEntity e) {
        AboutUsParticipantResponse r = new AboutUsParticipantResponse();
        r.setId(e.getId());
        r.setName(nameMap(e));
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
        e.setNameAz(getOrNull(request.getName(), "az"));
        e.setNameEn(getOrNull(request.getName(), "en"));
        e.setNameUz(getOrNull(request.getName(), "uz"));
        e.setImageUrl(request.getImageUrl());
        e.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        return toResponse(repository.save(e));
    }

    @Override
    public AboutUsParticipantResponse update(Long id, AboutUsParticipantRequest request) {
        AboutUsParticipantEntity e = repository.findById(id)
                .orElseThrow(() -> new AboutUsParticipantNotFoundException(id));
        e.setNameAz(getOrNull(request.getName(), "az"));
        e.setNameEn(getOrNull(request.getName(), "en"));
        e.setNameUz(getOrNull(request.getName(), "uz"));
        e.setImageUrl(request.getImageUrl());
        if (request.getSortOrder() != null) e.setSortOrder(request.getSortOrder());
        return toResponse(repository.save(e));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new AboutUsParticipantNotFoundException(id);
        repository.deleteById(id);
    }
}