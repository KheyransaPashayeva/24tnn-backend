package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanetRepository extends JpaRepository<Planet, Long> {

    // Planetləri qarışıq yox, Günəşə yaxınlığına görə sıralayır
    List<Planet> findAllByOrderByOrderFromSunAsc();
}
