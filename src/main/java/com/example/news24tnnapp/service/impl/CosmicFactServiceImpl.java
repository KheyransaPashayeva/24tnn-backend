package com.example.news24tnnapp.service.impl;
import com.example.news24tnnapp.dao.repository.CosmicFactRepository;
import com.example.news24tnnapp.mapper.CosmicFactMapper;
import com.example.news24tnnapp.model.request.CosmicFactRequest;
import com.example.news24tnnapp.model.response.CosmicFactResponse;
import com.example.news24tnnapp.service.CosmicFactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CosmicFactServiceImpl implements CosmicFactService {

    private final CosmicFactRepository repository;
    private final CosmicFactMapper mapper;

    @Override
    public void createFact(CosmicFactRequest request) {
        repository.save(mapper.toEntity(request));
    }

    @Override
    public List<CosmicFactResponse> getAllFacts() {
        return mapper.toResponseList(repository.findAllByOrderByPriorityAsc());
    }

    @Override
    public void deleteFact(Long id) {
        repository.deleteById(id);
    }
}