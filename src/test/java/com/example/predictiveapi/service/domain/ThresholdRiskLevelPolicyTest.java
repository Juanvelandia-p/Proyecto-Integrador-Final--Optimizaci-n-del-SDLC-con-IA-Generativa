package com.example.predictiveapi.service.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ThresholdRiskLevelPolicyTest {

    private final ThresholdRiskLevelPolicy policy = new ThresholdRiskLevelPolicy();

    @Test
    @DisplayName("evaluate debe retornar HIGH cuando predicted supera threshold")
    void shouldReturnHighWhenPredictedIsGreaterThanThreshold() {
        String result = policy.evaluate(BigDecimal.valueOf(120), BigDecimal.valueOf(100));

        assertEquals("HIGH", result);
    }

    @Test
    @DisplayName("evaluate debe retornar NORMAL cuando predicted no supera threshold")
    void shouldReturnNormalWhenPredictedIsLessOrEqualThreshold() {
        String result = policy.evaluate(BigDecimal.valueOf(100), BigDecimal.valueOf(100));

        assertEquals("NORMAL", result);
    }
}
