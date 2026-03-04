package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.Advertisement;
import org.springframework.web.multipart.MultipartFile;

public interface AdvertisementService {
    Advertisement createAd(MultipartFile logo, String title, String targetUrl);
}
