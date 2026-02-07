package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Partnership;
import com.example.news24tnnapp.dao.repository.PartnershipRepository;
import com.example.news24tnnapp.mapper.PartnershipMapper;
import com.example.news24tnnapp.model.dto.PartnershipDto;
import com.example.news24tnnapp.service.PartnershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@RequiredArgsConstructor
public class PartnershipServiceImpl implements PartnershipService {
    private final PartnershipRepository repository;
    private final PartnershipMapper mapper;
    private final EmailService emailService;

    @Override
    @Transactional
    public void submitRequest(PartnershipDto request) {

        // 1. DTO-nu Entity-yə çeviririk (Mapper ilə təmiz kod)
        Partnership entity = mapper.toEntity(request);

        // 2. Bazaya qeyd edirik (Məlumat itməsin)
        repository.save(entity);

        // 3. Email göndəririk (Asinxron/Arxa planda)
        emailService.sendPartnershipNotification(
                request.getFullName(),
                request.getCompanyName(),
                request.getPhoneNumber(),
                request.getEmail()
        );
    }

}
