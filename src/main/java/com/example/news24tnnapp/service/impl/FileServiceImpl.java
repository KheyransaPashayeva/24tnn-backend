package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.service.FileService;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import java.util.List;

@Slf4j
@Service
public class FileServiceImpl implements FileService {
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Value("${file.allowed-types}")
    private List<String> allowedTypes;

    private final Tika tika = new Tika();

    @Override
    public String saveFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("Fayl boş ola bilməz!");
        }

        try {
            // 1. Apache Tika ilə faylın həqiqi tipini yoxla
            String detectedType = tika.detect(file.getInputStream());
            log.info("Yüklənilən faylın tipi: {}", detectedType);

            if (!allowedTypes.contains(detectedType)) {
                log.error("İcazə verilməyən fayl tipi: {}", detectedType);
                throw new RuntimeException("Bu tip faylların yüklənməsinə icazə verilmir: " + detectedType);
            }

            // 2. Yükləmə qovluğunu yoxla və yoxdursa yarat
            Path root = Paths.get(uploadDir);
            if (!Files.exists(root)) {
                Files.createDirectories(root);
            }

            // 3. Unikal fayl adı yarat (UUID ilə)
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            // 4. Faylı hədəf qovluğa köçür
            Files.copy(file.getInputStream(), root.resolve(fileName));

            log.info("Fayl uğurla saxlanıldı: {}", fileName);
            return fileName;

        } catch (IOException e) {
            log.error("Fayl saxlanarkən xəta baş verdi: {}", e.getMessage());
            throw new RuntimeException("Fayl yaddaşa yazıla bilmədi!");
        }
    }

    @Override
    public void deleteFile(String fileName) {
        try {
            Path file = Paths.get(uploadDir).resolve(fileName);
            Files.deleteIfExists(file);
            log.info("Fayl sistemdən silindi: {}", fileName);
        } catch (IOException e) {
            log.error("Fayl silinərkən xəta: {}", e.getMessage());
        }
    }
}
