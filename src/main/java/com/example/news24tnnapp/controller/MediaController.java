package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.response.MediaResponse;
import com.example.news24tnnapp.service.FileService;
import com.example.news24tnnapp.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/v1/media")
@RequiredArgsConstructor
public class MediaController {

        private final FileService fileService;
        private final MediaService mediaService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
            // 1. Faylı diskə yaz və adını götür
            String fileName = fileService.saveFile(file);

            // 2. Fayl üçün tam URL yarat
            // Məsələn: http://localhost:8082/news-24tnn-app/uploads/uuid_name.jpg
            String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/")
                    .path(fileName)
                    .toUriString();

            return ResponseEntity.ok(fileDownloadUri);
        }

    // Birdən çox şəkil yükləmək üçün POST metodu
    @PostMapping(value = "/upload-multiple", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<List<MediaResponse>> uploadMultipleFiles(
            @RequestPart("files") List<MultipartFile> files, // Fiziki şəkillər
            @RequestParam("titles") List<String> titles,     // Hər şəkil üçün sadə String başlıq
            @RequestParam("newsId") Long newsId,             // Aid olduğu xəbər
            @RequestParam(value = "coverIndex", required = false) Integer coverIndex // Hansı cover-dir (0, 1, 2...)
    ) {
        // MediaServiceImpl daxilində sənin FileService-in çağırılır və bazaya yazılır
        List<MediaResponse> uploadedMedia = mediaService.uploadMultipleMedia(files, titles, newsId, coverIndex);

        return ResponseEntity.ok(uploadedMedia);
    }

    // Tək bir şəkli silmək üçün (Həm diskdən, həm bazadan)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedia(@PathVariable Long id) {
        mediaService.deleteMedia(id);
        return ResponseEntity.noContent().build();
    }

    }
