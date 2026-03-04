package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Media;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.dao.repository.MediaRepository;
import com.example.news24tnnapp.dao.repository.NewsRepository;
import com.example.news24tnnapp.model.response.MediaResponse;
import com.example.news24tnnapp.service.FileService;
import com.example.news24tnnapp.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {
    private final MediaRepository mediaRepository;
    private final FileService fileService; // Sənin Tika və UUID istifadə edən servisin
    private final NewsRepository newsRepository;

    @Override
    @Transactional
    public List<MediaResponse> uploadMultipleMedia(List<MultipartFile> files, List<String> titles, Long newsId, Integer coverIndex) {

        News news = newsRepository.findById(newsId)
                .orElseThrow(() -> new RuntimeException("Xəbər tapılmadı!"));

        // Əgər yeni cover seçilirsə, köhnəni sıfırla
        if (coverIndex != null) {
            mediaRepository.resetCoverForNews(newsId);
        }

        List<MediaResponse> responses = new ArrayList<>();

        for (int i = 0; i < files.size(); i++) {
            // Sənin FileServiceImpl.saveFile metodunu çağırıb fiziki adı alırıq
            String fileName = fileService.saveFile(files.get(i));

            Media media = Media.builder()
                    .fileName(fileName)
                    .fileUrl("/uploads/" + fileName)
                    .fileType(files.get(i).getContentType())
                    .title(titles.get(i)) // Sadə String olaraq mənimsədirik
                    .isCover(coverIndex != null && i == coverIndex)
                    .news(news)
                    .build();

            mediaRepository.save(media);
            responses.add(new MediaResponse(media.getId(), media.getFileUrl(), media.getFileType(), media.getTitle(), media.isCover()));
        }
        return responses;
    }

    @Override
    @Transactional
    public void deleteMedia(Long id) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Media tapılmadı!"));

        // Sənin FileServiceImpl.deleteFile metodunu çağırıb diskdən silirik
        fileService.deleteFile(media.getFileName());

        mediaRepository.delete(media);
    }
}
