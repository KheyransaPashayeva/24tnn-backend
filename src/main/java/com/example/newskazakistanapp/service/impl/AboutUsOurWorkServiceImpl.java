package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.AboutUsOurWorkEntity;
import com.example.newskazakistanapp.dao.repository.AboutUsOurWorkRepository;
import com.example.newskazakistanapp.exception.AboutUsOurWorkNotFoundException;
import com.example.newskazakistanapp.model.request.AboutUsOurWorkRequest;
import com.example.newskazakistanapp.model.response.AboutUsOurWorkResponse;
import com.example.newskazakistanapp.service.AboutUsOurWorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AboutUsOurWorkServiceImpl implements AboutUsOurWorkService {

    private final AboutUsOurWorkRepository repository;

    private static String getOrNull(Map<String, String> map, String key) {
        return map != null ? map.get(key) : null;
    }

    private static Map<String, String> titleMap(AboutUsOurWorkEntity e) {
        Map<String, String> m = new HashMap<>();
        m.put("az", e.getTitleAz());
        m.put("en", e.getTitleEn());
        m.put("uz", e.getTitleUz());
        return m;
    }

    private static Map<String, String> descriptionMap(AboutUsOurWorkEntity e) {
        Map<String, String> m = new HashMap<>();
        m.put("az", e.getDescriptionAz());
        m.put("en", e.getDescriptionEn());
        m.put("uz", e.getDescriptionUz());
        return m;
    }

    private AboutUsOurWorkResponse toResponse(AboutUsOurWorkEntity e) {
        AboutUsOurWorkResponse r = new AboutUsOurWorkResponse();
        r.setId(e.getId());
        r.setTitle(titleMap(e));
        r.setDescription(descriptionMap(e));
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
        e.setTitleAz(getOrNull(request.getTitle(), "az"));
        e.setTitleEn(getOrNull(request.getTitle(), "en"));
        e.setTitleUz(getOrNull(request.getTitle(), "uz"));
        e.setDescriptionAz(getOrNull(request.getDescription(), "az"));
        e.setDescriptionEn(getOrNull(request.getDescription(), "en"));
        e.setDescriptionUz(getOrNull(request.getDescription(), "uz"));
        e.setImageUrl(request.getImageUrl());
        e.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);
        return toResponse(repository.save(e));
    }

    @Override
    public AboutUsOurWorkResponse update(Long id, AboutUsOurWorkRequest request) {
        AboutUsOurWorkEntity e = repository.findById(id)
                .orElseThrow(() -> new AboutUsOurWorkNotFoundException(id));
        e.setTitleAz(getOrNull(request.getTitle(), "az"));
        e.setTitleEn(getOrNull(request.getTitle(), "en"));
        e.setTitleUz(getOrNull(request.getTitle(), "uz"));
        e.setDescriptionAz(getOrNull(request.getDescription(), "az"));
        e.setDescriptionEn(getOrNull(request.getDescription(), "en"));
        e.setDescriptionUz(getOrNull(request.getDescription(), "uz"));
        e.setImageUrl(request.getImageUrl());
        if (request.getSortOrder() != null) e.setSortOrder(request.getSortOrder());
        return toResponse(repository.save(e));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new AboutUsOurWorkNotFoundException(id);
        repository.deleteById(id);
    }
}