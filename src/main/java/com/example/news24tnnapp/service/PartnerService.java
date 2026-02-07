package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.PartnerRequest;
import com.example.news24tnnapp.model.response.PartnerResponse;
import java.util.List;

public interface PartnerService {

    // Saytın aşağısındakı dairəvi loqolar üçün (Yalnız aktivlər)
    List<PartnerResponse> getActivePartners();

    // Admin panel üçün (Hamısı)
    List<PartnerResponse> getAllPartnersForAdmin();

    // CRUD əməliyyatları
    PartnerResponse createPartner(PartnerRequest request);

    PartnerResponse updatePartner(Long id, PartnerRequest request);

    void deletePartner(Long id);
}