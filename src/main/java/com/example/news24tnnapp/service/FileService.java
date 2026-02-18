package com.example.news24tnnapp.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String saveFile(MultipartFile file); // Faylı yoxlayır, saxlayır və adını qaytarır
    void deleteFile(String fileName);    // Lazım olduqda faylı silir

    /**
     * Backward-compatible alias.
     * Bəzi servislər `uploadFile(...)` adlandırmasını istifadə edir.
     */
    default String uploadFile(MultipartFile file) {
        return saveFile(file);
    }
}
