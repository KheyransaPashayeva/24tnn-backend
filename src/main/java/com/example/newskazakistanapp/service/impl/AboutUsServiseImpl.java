//package com.example.newskazakistanapp.service.impl;
//
//import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
//import com.example.newskazakistanapp.dao.repository.AboutUsRepository;
//import com.example.newskazakistanapp.exception.AboutUsNotFoundException;
//import com.example.newskazakistanapp.mapper.AboutUsMapper;
//import com.example.newskazakistanapp.model.request.AboutUsRequest;
//import com.example.newskazakistanapp.model.response.AboutUsResponse;
//import com.example.newskazakistanapp.service.AboutUsService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//
//@Service
//@RequiredArgsConstructor
//public class AboutUsServiseImpl implements AboutUsService {
//    private final AboutUsRepository aboutUsRepository;
//    private final AboutUsMapper aboutUsMapper;
//
//    @Override
//    public List<AboutUsResponse> getAll() {
//        return aboutUsRepository.findAll()
//                .stream()
//                .map(aboutUsMapper::toResponse)
//                .toList();
//    }
//
//    @Override
//    public AboutUsResponse getById(Long id) {
//        AboutUsEntity entity = aboutUsRepository.findById(id)
//                .orElseThrow(() -> new AboutUsNotFoundException(id));
//        return aboutUsMapper.toResponse(entity);
//    }
//
//    @Override
//    public AboutUsResponse create(AboutUsRequest request) {
//        AboutUsEntity entity = aboutUsMapper.toEntity(request);
//        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
//    }
//
//
//    @Override
//    public AboutUsResponse update(Long id, AboutUsRequest request) {
//        AboutUsEntity entity = aboutUsRepository.findById(id)
//                .orElseThrow(() -> new AboutUsNotFoundException(id));
//
//        aboutUsMapper.updateEntityFromRequest(request, entity);
//
//        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
//    }
//
//    @Override
//    public void delete(Long id) {
//        AboutUsEntity entity = aboutUsRepository.findById(id)
//                .orElseThrow(() -> new AboutUsNotFoundException(id));
//        aboutUsRepository.delete(entity);
//    }
//
//
//}
//
package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
import com.example.newskazakistanapp.dao.repository.AboutUsRepository;
import com.example.newskazakistanapp.exception.AboutUsNotFoundException;
import com.example.newskazakistanapp.mapper.AboutUsMapper;
import com.example.newskazakistanapp.model.request.AboutUsRequest;
import com.example.newskazakistanapp.model.response.AboutUsResponse;
import com.example.newskazakistanapp.service.AboutUsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AboutUsServiseImpl implements AboutUsService {
    private final AboutUsRepository aboutUsRepository;
    private final AboutUsMapper aboutUsMapper;

    private static String getOrNull(Map<String, String> map, String key) {
        return map != null ? map.get(key) : null;
    }

    private static Map<String, String> titleMap(AboutUsEntity e) {
        Map<String, String> m = new HashMap<>();
        m.put("az", e.getTitleAz());
        m.put("en", e.getTitleEn());
        m.put("uz", e.getTitleUz());
        return m;
    }

    private static Map<String, String> descriptionMap(AboutUsEntity e) {
        Map<String, String> m = new HashMap<>();
        m.put("az", e.getDescriptionAz());
        m.put("en", e.getDescriptionEn());
        m.put("uz", e.getDescriptionUz());
        return m;
    }

    private AboutUsResponse toResponseWithMaps(AboutUsEntity entity) {
        AboutUsResponse r = aboutUsMapper.toResponse(entity);
        r.setTitle(titleMap(entity));
        r.setDescription(descriptionMap(entity));
        return r;
    }

    @Override
    public AboutUsResponse getInfo() {
        return aboutUsRepository.findFirstByOrderByIdAsc()
                .map(this::toResponseWithMaps)
                .orElseThrow(() -> new AboutUsNotFoundException("About us info tapılmadı. Əvvəlcə bir info yaradın."));
    }

    @Override
    public List<AboutUsResponse> getAll() {
        return aboutUsRepository.findAll().stream()
                .map(this::toResponseWithMaps)
                .toList();
    }

    @Override
    public AboutUsResponse getById(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        return toResponseWithMaps(entity);
    }

    @Override
    public AboutUsResponse create(AboutUsRequest request) {
        AboutUsEntity entity = new AboutUsEntity();
        entity.setTitleAz(getOrNull(request.getTitle(), "az"));
        entity.setTitleEn(getOrNull(request.getTitle(), "en"));
        entity.setTitleUz(getOrNull(request.getTitle(), "uz"));
        entity.setDescriptionAz(getOrNull(request.getDescription(), "az"));
        entity.setDescriptionEn(getOrNull(request.getDescription(), "en"));
        entity.setDescriptionUz(getOrNull(request.getDescription(), "uz"));
        entity.setImageUrl(request.getImageUrl());
        return toResponseWithMaps(aboutUsRepository.save(entity));
    }

    @Override
    public AboutUsResponse update(Long id, AboutUsRequest request) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        entity.setTitleAz(getOrNull(request.getTitle(), "az"));
        entity.setTitleEn(getOrNull(request.getTitle(), "en"));
        entity.setTitleUz(getOrNull(request.getTitle(), "uz"));
        entity.setDescriptionAz(getOrNull(request.getDescription(), "az"));
        entity.setDescriptionEn(getOrNull(request.getDescription(), "en"));
        entity.setDescriptionUz(getOrNull(request.getDescription(), "uz"));
        entity.setImageUrl(request.getImageUrl());
        return toResponseWithMaps(aboutUsRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        aboutUsRepository.delete(entity);
    }
}