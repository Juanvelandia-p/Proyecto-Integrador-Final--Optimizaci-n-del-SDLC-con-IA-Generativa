package com.example.predictiveapi.dto;

import java.math.BigDecimal;

public record PredictionResponse(
        String organizationId,
        String period,
        BigDecimal predictedEmissions,
        String riskLevel,
        String message
) {
}
