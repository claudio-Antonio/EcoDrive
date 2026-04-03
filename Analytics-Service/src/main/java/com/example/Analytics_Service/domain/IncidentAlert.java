package com.example.Analytics_Service.domain;

import com.example.Analytics_Service.enums.Severity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "tb_incident_alert")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IncidentAlert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String vehicleId;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private Instant createdAt;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Severity severity;
}
