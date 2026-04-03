package com.example.Analytics_Service.repositories;

import com.example.Analytics_Service.domain.IncidentAlert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentAlertRepository extends JpaRepository<IncidentAlert, Long> {
}
