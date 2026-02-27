package com.example.predictiveapi.service.domain;

import java.math.BigDecimal;

public interface PredictionCalculator {
    BigDecimal calculate(BigDecimal currentEmissions);
}
