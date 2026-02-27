package com.example.predictiveapi.service.domain;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class TrendBasedPredictionCalculator implements PredictionCalculator {

    private static final BigDecimal TREND_FACTOR = BigDecimal.valueOf(1.08);

    @Override
    public BigDecimal calculate(BigDecimal currentEmissions) {
        // Encapsula la regla de cálculo para facilitar reemplazo por un modelo ML real.
        return currentEmissions.multiply(TREND_FACTOR)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
