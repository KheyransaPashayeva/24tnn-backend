
package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.AboutUsOurWorkEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AboutUsOurWorkRepository extends JpaRepository<AboutUsOurWorkEntity, Long> {

    List<AboutUsOurWorkEntity> findAllByOrderBySortOrderAsc();
}
