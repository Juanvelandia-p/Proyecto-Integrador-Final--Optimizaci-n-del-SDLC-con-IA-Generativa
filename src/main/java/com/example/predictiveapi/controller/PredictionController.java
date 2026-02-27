package com.example.predictiveapi.controller;

import com.example.predictiveapi.dto.PredictionRequest;
import com.example.predictiveapi.dto.PredictionResponse;
import com.example.predictiveapi.service.PredictionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/predict")
public class PredictionController {

    private final PredictionService predictionService;

    public PredictionController(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping
    public ResponseEntity<PredictionResponse> predict(@Valid @RequestBody PredictionRequest request) {
        // Validación automática por anotaciones antes de entrar al servicio.
        PredictionResponse prediction = predictionService.predict(request);
        return ResponseEntity.ok(prediction);
    }
}
