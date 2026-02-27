package com.example.predictiveapi.service.domain;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ThresholdRiskLevelPolicy implements RiskLevelPolicy {

    private static final String HIGH_RISK = "HIGH";
    private static final String NORMAL_RISK = "NORMAL";

    @Override
    public String evaluate(BigDecimal predicted, BigDecimal threshold) {
        // Política explícita para separar criterio de riesgo de la orquestación del servicio.
        return predicted.compareTo(threshold) > 0 ? HIGH_RISK : NORMAL_RISK;
    }
}
