//package com.example.newskazakistanapp.dao.repository;
//
//import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface AboutUsRepository extends JpaRepository<AboutUsEntity, Long> {
//
//}
package com.example.newskazakistanapp.dao.repository;

import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AboutUsRepository extends JpaRepository<AboutUsEntity, Long> {

    /**
     * Səhifənin ən yuxarısı üçün info (başlıq, əsas mətn, böyük şəkil) – ilk record
     */
    Optional<AboutUsEntity> findFirstByOrderByIdAsc();
}