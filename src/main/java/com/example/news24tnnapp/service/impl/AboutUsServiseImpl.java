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
package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.AboutUsEntity;
import com.example.news24tnnapp.dao.repository.AboutUsRepository;
import com.example.news24tnnapp.exception.AboutUsNotFoundException;
import com.example.news24tnnapp.mapper.AboutUsMapper;
import com.example.news24tnnapp.model.request.AboutUsRequest;
import com.example.news24tnnapp.model.response.AboutUsResponse;
import com.example.news24tnnapp.service.AboutUsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AboutUsServiseImpl implements AboutUsService {
    private final AboutUsRepository aboutUsRepository;
    private final AboutUsMapper aboutUsMapper;

    @Override
    public AboutUsResponse getInfo() {
        return aboutUsRepository.findFirstByOrderByIdAsc()
                .map(aboutUsMapper::toResponse)
                .orElseThrow(() -> new AboutUsNotFoundException("About us info tapılmadı. Əvvəlcə bir info yaradın."));
    }

    @Override
    public List<AboutUsResponse> getAll() {
        return aboutUsRepository.findAll().stream()
                .map(aboutUsMapper::toResponse)
                .toList();
    }

    @Override
    public AboutUsResponse getById(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        return aboutUsMapper.toResponse(entity);
    }

    @Override
    public AboutUsResponse create(AboutUsRequest request) {
        AboutUsEntity entity = new AboutUsEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setImageUrl(request.getImageUrl());
        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
    }

    @Override
    public AboutUsResponse update(Long id, AboutUsRequest request) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));

        if (request.getTitle() != null) entity.setTitle(request.getTitle());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getImageUrl() != null) entity.setImageUrl(request.getImageUrl());

        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        aboutUsRepository.delete(entity);
    }
}