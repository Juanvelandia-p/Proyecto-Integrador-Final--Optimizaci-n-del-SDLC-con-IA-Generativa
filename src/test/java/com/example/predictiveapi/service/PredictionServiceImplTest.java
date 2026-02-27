package com.example.predictiveapi.service;

import com.example.predictiveapi.dto.PredictionRequest;
import com.example.predictiveapi.dto.PredictionResponse;
import com.example.predictiveapi.exception.PredictionProcessingException;
import com.example.predictiveapi.service.domain.PredictionCalculator;
import com.example.predictiveapi.service.domain.RiskLevelPolicy;
import com.example.predictiveapi.service.impl.PredictionServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PredictionServiceImplTest {

    @Mock
    private PredictionCalculator predictionCalculator;

    @Mock
    private RiskLevelPolicy riskLevelPolicy;

    @InjectMocks
    private PredictionServiceImpl predictionService;

    @Test
    @DisplayName("predict debe construir respuesta correctamente")
    void shouldBuildPredictionResponse() {
        PredictionRequest request = new PredictionRequest(
                "org-001",
                "2026-02",
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(110)
        );

        when(predictionCalculator.calculate(BigDecimal.valueOf(100))).thenReturn(BigDecimal.valueOf(108.00));
        when(riskLevelPolicy.evaluate(BigDecimal.valueOf(108.00), BigDecimal.valueOf(110))).thenReturn("NORMAL");

        PredictionResponse response = predictionService.predict(request);

        assertEquals("org-001", response.organizationId());
        assertEquals("2026-02", response.period());
        assertEquals(BigDecimal.valueOf(108.00), response.predictedEmissions());
        assertEquals("NORMAL", response.riskLevel());
        assertEquals("Predicción generada correctamente", response.message());
    }

    @Test
    @DisplayName("predict debe encapsular excepciones de cálculo en excepción de dominio")
    void shouldWrapCalculationExceptions() {
        PredictionRequest request = new PredictionRequest(
                "org-001",
                "2026-02",
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(110)
        );

        when(predictionCalculator.calculate(BigDecimal.valueOf(100)))
                .thenThrow(new IllegalArgumentException("input inválido"));

        assertThrows(PredictionProcessingException.class, () -> predictionService.predict(request));
    }
}
