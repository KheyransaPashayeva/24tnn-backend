package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.response.MediaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {
    // Birdən çox şəkli, başlıqları (String) və cover indeksini qəbul edən metod
    List<MediaResponse> uploadMultipleMedia(List<MultipartFile> files,
                                            List<String> titles,
                                            Long newsId,
                                            Integer coverIndex);

    // Medianı həm bazadan, həm də fiziki diskdən silən metod
    void deleteMedia(Long id);
}
