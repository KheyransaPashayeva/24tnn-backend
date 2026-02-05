//package com.example.newskazakistanapp.service.impl;
//
//import com.example.newskazakistanapp.dao.entity.AstronavtikaEntity;
//import com.example.newskazakistanapp.dao.repository.AstronavtikaRepository;
//import com.example.newskazakistanapp.exception.AstronavtikaNotFoundException;
//import com.example.newskazakistanapp.mapper.AstronavtikaMapper;
//import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
//import java.util.List;
//import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
//import com.example.newskazakistanapp.service.AstronavtikaService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class AstronavtikaServiceImpl implements AstronavtikaService {
//
//    private final AstronavtikaRepository astronavtikaRepository;
//    private final AstronavtikaMapper astronavtikaMapper;
//
//
//    @Override
//    public List<AstronavtikaResponse> getAll(){
//        return astronavtikaRepository.findAll()
//                .stream()
//                .map(astronavtikaMapper::toResponse)
//                .toList();
//    }
//
//    @Override
//    public AstronavtikaResponse getById(Long id){
//        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
//                .orElseThrow(() -> new AstronavtikaNotFoundException(id));
//        return astronavtikaMapper.toResponse(entity);
//    }
//
//    @Override
//    public AstronavtikaResponse create(AstronavtikaRequest astronavtikaRequest){
//        AstronavtikaEntity astronavtikaEntity = astronavtikaMapper.toEntity(astronavtikaRequest);
//        return astronavtikaMapper.toResponse(astronavtikaRepository.save(astronavtikaEntity));
//    }
//
//    @Override
//    public AstronavtikaResponse update(Long id, AstronavtikaRequest request) {
//        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
//                .orElseThrow(() -> new AstronavtikaNotFoundException(id));
//
//        astronavtikaMapper.updateEntityFromRequest(request, entity);
//
//        return astronavtikaMapper.toResponse(astronavtikaRepository.save(entity));
//    }
//
//    @Override
//    public void delete(Long id){
//        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
//                .orElseThrow(() -> new AstronavtikaNotFoundException(id));
//        astronavtikaRepository.delete(entity);
//    }
//}
package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.AstronavtikaEntity;
import com.example.newskazakistanapp.dao.repository.AstronavtikaRepository;
import com.example.newskazakistanapp.exception.AstronavtikaNotFoundException;
import com.example.newskazakistanapp.mapper.AstronavtikaMapper;
import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
import java.util.List;
import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
import com.example.newskazakistanapp.service.AstronavtikaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AstronavtikaServiceImpl implements AstronavtikaService {

    private final AstronavtikaRepository astronavtikaRepository;
    private final AstronavtikaMapper astronavtikaMapper;


    @Override
    public List<AstronavtikaResponse> getAll(){
        return astronavtikaRepository.findAll()
                .stream()
                .map(astronavtikaMapper::toResponse)
                .toList();
    }

    @Override
    public AstronavtikaResponse getById(Long id){
        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
                .orElseThrow(() -> new AstronavtikaNotFoundException(id));
        return astronavtikaMapper.toResponse(entity);
    }

    @Override
    public AstronavtikaResponse create(AstronavtikaRequest astronavtikaRequest){
        AstronavtikaEntity astronavtikaEntity = astronavtikaMapper.toEntity(astronavtikaRequest);
        return astronavtikaMapper.toResponse(astronavtikaRepository.save(astronavtikaEntity));
    }

    @Override
    public AstronavtikaResponse update(Long id, AstronavtikaRequest request) {
        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
                .orElseThrow(() -> new AstronavtikaNotFoundException(id));

        astronavtikaMapper.updateEntityFromRequest(request, entity);

        return astronavtikaMapper.toResponse(astronavtikaRepository.save(entity));
    }

    @Override
    public void delete(Long id){
        AstronavtikaEntity entity = astronavtikaRepository.findById(id)
                .orElseThrow(() -> new AstronavtikaNotFoundException(id));
        astronavtikaRepository.delete(entity);
    }
}