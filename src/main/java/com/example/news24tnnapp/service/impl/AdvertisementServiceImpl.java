package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Advertisement;
import com.example.news24tnnapp.dao.repository.AdvertisementRepository;
import com.example.news24tnnapp.service.AdvertisementService;
import com.example.news24tnnapp.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
@RequiredArgsConstructor
public class AdvertisementServiceImpl implements AdvertisementService {
    private final AdvertisementRepository advertisementRepository;
    private final FileService fileService;
    @Override
    public Advertisement createAd(MultipartFile logo, String title, String targetUrl) {
// 1. Loqonu diskə yaz
        String fileName = fileService.saveFile(logo);

        // 2. Reklamı bazaya qeyd et
        Advertisement ad = Advertisement.builder()
                .title(title)
                .imageUrl("/uploads/" + fileName)
                .targetUrl(targetUrl)
                .active(true)
                .build();

        return advertisementRepository.save(ad);
    }
}
