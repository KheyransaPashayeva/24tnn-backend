package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Partner;
import com.example.news24tnnapp.dao.repository.PartnerRepository;
import com.example.news24tnnapp.exception.PartnerNotFoundException; // Öz yazdığımız exception
import com.example.news24tnnapp.mapper.PartnerMapper;
import com.example.news24tnnapp.model.request.PartnerRequest;
import com.example.news24tnnapp.model.response.PartnerResponse;
import com.example.news24tnnapp.service.PartnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PartnerServiceImpl implements PartnerService {

    private final PartnerRepository partnerRepository;
    private final PartnerMapper partnerMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerResponse> getActivePartners() {
        return partnerMapper.toResponseList(
                partnerRepository.findAllByIsActiveTrueOrderByPriorityAsc()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<PartnerResponse> getAllPartnersForAdmin() {
        return partnerMapper.toResponseList(
                partnerRepository.findAllByOrderByPriorityAsc()
        );
    }

    @Override
    @Transactional
    public PartnerResponse createPartner(PartnerRequest request) {
        Partner partner = partnerMapper.toEntity(request);

        // Sıra nömrəsi yoxdursa, siyahının sonuna atırıq
        if (partner.getPriority() == null) {
            partner.setPriority(999);
        }
        // Default olaraq aktiv edirik
        if (request.getIsActive() == null) {
            partner.setActive(true);
        }

        return partnerMapper.toResponse(partnerRepository.save(partner));
    }

    @Override
    @Transactional
    public PartnerResponse updatePartner(Long id, PartnerRequest request) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new PartnerNotFoundException("Tərəfdaş tapılmadı! ID: " + id));
        partnerMapper.updateEntityFromRequest(request, partner);

        return partnerMapper.toResponse(partnerRepository.save(partner));
    }

    @Override
    @Transactional
    public void deletePartner(Long id) {
        if (!partnerRepository.existsById(id)) {
            throw new PartnerNotFoundException("Silinəcək tərəfdaş tapılmadı! ID: " + id);
        }
        partnerRepository.deleteById(id);
    }
}