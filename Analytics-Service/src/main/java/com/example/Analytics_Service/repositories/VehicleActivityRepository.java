package com.example.Analytics_Service.repositories;

import com.example.Analytics_Service.domain.VehicleActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleActivityRepository extends JpaRepository<VehicleActivity, Long> {
    List<VehicleActivity> findByVehicleIdOrderByTimestampDesc(String vehicleId);
}
