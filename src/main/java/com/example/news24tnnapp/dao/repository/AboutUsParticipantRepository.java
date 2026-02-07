
package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.AboutUsParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AboutUsParticipantRepository extends JpaRepository<AboutUsParticipantEntity, Long> {

    List<AboutUsParticipantEntity> findAllByOrderBySortOrderAsc();
}
