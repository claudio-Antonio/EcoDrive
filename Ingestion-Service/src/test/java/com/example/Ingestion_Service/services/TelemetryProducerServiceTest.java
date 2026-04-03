package com.example.Ingestion_Service.services;

import static org.junit.jupiter.api.Assertions.*;
import com.example.Ingestion_Service.dto.TelemetryDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.Instant;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TelemetryProducerServiceTest {

    @Mock
    private KafkaTemplate<String, TelemetryDTO> kafkaTemplate;

    @InjectMocks
    private TelemetryProducerService service;

    private TelemetryDTO validDTO;

    @BeforeEach
    void setUp() {
        validDTO = new TelemetryDTO("VH-001", 80.0, 50.0, -23.55, -46.63, Instant.now());
    }

    @Test
    @DisplayName("Should send message when speed is valid")
    void shouldSendMessageWhenSpeedIsValid() {
        service.processAndSend(validDTO);

        verify(kafkaTemplate, times(1)).send("ingestion-topic", validDTO);
    }

    @Test
    @DisplayName("Should not send message when speed is negative")
    void shouldNotSendMessageWhenSpeedIsNegative() {
        TelemetryDTO negativeSpeedDTO = new TelemetryDTO("VH-001", -10.0, 50.0, -23.55, -46.63, Instant.now());

        service.processAndSend(negativeSpeedDTO);

        verify(kafkaTemplate, never()).send(anyString(), any(TelemetryDTO.class));
    }

    @Test
    @DisplayName("Should send message when speed is zero")
    void shouldSendMessageWhenSpeedIsZero() {
        TelemetryDTO zeroSpeedDTO = new TelemetryDTO("VH-001", 0.0, 50.0, -23.55, -46.63, Instant.now());

        service.processAndSend(zeroSpeedDTO);

        verify(kafkaTemplate, times(1)).send("ingestion-topic", zeroSpeedDTO);
    }

    @Test
    @DisplayName("Should send message to correct topic")
    void shouldSendToCorrectTopic() {
        service.processAndSend(validDTO);

        verify(kafkaTemplate).send(eq("ingestion-topic"), eq(validDTO));
    }
}