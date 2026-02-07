package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Partnership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnershipRepository extends JpaRepository<Partnership, Long> {
    // Gələcəkdə "oxunmamış mesajları gətir" lazım olsa:
    // List<PartnershipRequest> findAllByIsReadFalse();
}