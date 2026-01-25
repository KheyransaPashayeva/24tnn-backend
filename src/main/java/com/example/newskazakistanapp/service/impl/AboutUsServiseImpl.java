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

import java.util.List;


@Service
@RequiredArgsConstructor
public class AboutUsServiseImpl implements AboutUsService {
    private final AboutUsRepository aboutUsRepository;
    private final AboutUsMapper aboutUsMapper;

    @Override
    public List<AboutUsResponse> getAll() {
        return aboutUsRepository.findAll()
                .stream()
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
        AboutUsEntity entity = aboutUsMapper.toEntity(request);
        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
    }


    @Override
    public AboutUsResponse update(Long id, AboutUsRequest request) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));

        aboutUsMapper.updateEntityFromRequest(request, entity);

        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new AboutUsNotFoundException(id));
        aboutUsRepository.delete(entity);
    }


}

