package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.CosmicFact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CosmicFactRepository extends JpaRepository<CosmicFact, Long> {
    // Ekranda soldan sağa düzülüşü qorumaq üçün priority-yə görə sıralayırıq
    List<CosmicFact> findAllByOrderByPriorityAsc();
}
