package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
import com.example.newskazakistanapp.dao.repository.AboutUsRepository;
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
    public List<AboutUsResponse> getAll(){
        return aboutUsRepository.findAll()
                .stream()
                .map(aboutUsMapper::toResponse)
                .toList();
    }

    @Override
    public AboutUsResponse getById(Long id) {
        AboutUsEntity entity = aboutUsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AboutUs not found"));
        return aboutUsMapper.toResponse(entity);
    }

    @Override
    public AboutUsResponse create(AboutUsRequest request){
        AboutUsEntity entity = aboutUsMapper.toEntity(request);
        return aboutUsMapper.toResponse(aboutUsRepository.save(entity));
    }

    @Override
    public AboutUsResponse update(Long id,AboutUsRequest request){
        AboutUsEntity aboutUsEntity =aboutUsRepository.findById(id)
                .orElseThrow(()->new RuntimeException("AboutUs not found"));
        aboutUsEntity.setTitle(request.getTitle());
        aboutUsEntity.setDescription(request.getDescription());

        return aboutUsMapper.toResponse(aboutUsRepository.save(aboutUsEntity));
    }

    @Override
    public void delete(Long id){
        aboutUsRepository.deleteById(id);
    }



    }

