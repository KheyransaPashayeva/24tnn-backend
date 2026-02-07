package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartnerRepository extends JpaRepository<Partner, Long> {

    // Sayt üçün: Yalnız aktivlər, vaciblik sırası ilə
    List<Partner> findAllByIsActiveTrueOrderByPriorityAsc();

    // Admin üçün: Hamısı
    List<Partner> findAllByOrderByPriorityAsc();
}