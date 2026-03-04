package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdvertisementRepository extends JpaRepository<Advertisement, Long> {

    // Saytın sağ tərəfində yalnız aktiv olan reklamları göstərmək üçün
    List<Advertisement> findAllByActiveTrue();
}