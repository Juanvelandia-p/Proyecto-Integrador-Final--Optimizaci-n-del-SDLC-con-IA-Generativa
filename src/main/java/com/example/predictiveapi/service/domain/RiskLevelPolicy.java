package com.example.predictiveapi.service.domain;

import java.math.BigDecimal;

public interface RiskLevelPolicy {
    String evaluate(BigDecimal predicted, BigDecimal threshold);
}
