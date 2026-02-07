package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Bir xəbərə aid bütün şərhləri gətir (Ən yenilər yuxarıda)
    List<Comment> findByNewsIdOrderByCreatedAtDesc(Long newsId);
}
