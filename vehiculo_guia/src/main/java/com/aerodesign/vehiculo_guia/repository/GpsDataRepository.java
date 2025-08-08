package com.aerodesign.vehiculo_guia.repository;

import com.aerodesign.vehiculo_guia.model.GpsData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GpsDataRepository extends JpaRepository<GpsData, Long> {
    GpsData findTopByOrderByTimestampDesc();
}
