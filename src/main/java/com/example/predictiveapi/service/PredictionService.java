package com.example.predictiveapi.service;

import com.example.predictiveapi.dto.PredictionRequest;
import com.example.predictiveapi.dto.PredictionResponse;

public interface PredictionService {
    PredictionResponse predict(PredictionRequest request);
}
