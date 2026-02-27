package com.example.predictiveapi.service.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TrendBasedPredictionCalculatorTest {

    private final TrendBasedPredictionCalculator calculator = new TrendBasedPredictionCalculator();

    @Test
    @DisplayName("calculate debe aplicar factor de tendencia y redondear a 2 decimales")
    void shouldApplyTrendFactor() {
        BigDecimal result = calculator.calculate(BigDecimal.valueOf(100.00));

        assertEquals(0, BigDecimal.valueOf(108.00).compareTo(result));
    }
}
