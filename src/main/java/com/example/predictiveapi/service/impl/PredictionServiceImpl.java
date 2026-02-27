package com.example.predictiveapi.service.impl;

import com.example.predictiveapi.dto.PredictionRequest;
import com.example.predictiveapi.dto.PredictionResponse;
import com.example.predictiveapi.exception.PredictionProcessingException;
import com.example.predictiveapi.service.domain.PredictionCalculator;
import com.example.predictiveapi.service.domain.RiskLevelPolicy;
import com.example.predictiveapi.service.PredictionService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PredictionServiceImpl implements PredictionService {

    private static final String SUCCESS_MESSAGE = "Predicción generada correctamente";
    private final PredictionCalculator predictionCalculator;
    private final RiskLevelPolicy riskLevelPolicy;

    public PredictionServiceImpl(PredictionCalculator predictionCalculator, RiskLevelPolicy riskLevelPolicy) {
        this.predictionCalculator = predictionCalculator;
        this.riskLevelPolicy = riskLevelPolicy;
    }

    @Override
    public PredictionResponse predict(PredictionRequest request) {
        try {
            // Orquesta el flujo sin mezclar reglas de cálculo/política de riesgo.
            BigDecimal predicted = predictionCalculator.calculate(request.currentEmissions());
            String riskLevel = riskLevelPolicy.evaluate(predicted, request.threshold());

            return buildResponse(request, predicted, riskLevel);
        } catch (ArithmeticException | IllegalArgumentException ex) {
            throw new PredictionProcessingException("No fue posible procesar la predicción", ex);
        }
    }

    private PredictionResponse buildResponse(PredictionRequest request, BigDecimal predicted, String riskLevel) {
        return new PredictionResponse(
                request.organizationId(),
                request.period(),
                predicted,
                riskLevel,
                SUCCESS_MESSAGE
        );
    }
}
