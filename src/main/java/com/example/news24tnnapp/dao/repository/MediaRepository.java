package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {
    // Müəyyən bir xəbərə aid olan bütün mediaları gətirmək üçün
    List<Media> findAllByNewsId(Long newsId);
    @Modifying
    @Query("UPDATE Media m SET m.isCover = false WHERE m.news.id = :newsId")
    void resetCoverForNews(Long newsId);
}