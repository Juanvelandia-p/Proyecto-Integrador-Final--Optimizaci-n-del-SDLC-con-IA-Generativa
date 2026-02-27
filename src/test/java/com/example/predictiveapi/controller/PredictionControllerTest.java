package com.example.predictiveapi.controller;

import com.example.predictiveapi.dto.PredictionRequest;
import com.example.predictiveapi.dto.PredictionResponse;
import com.example.predictiveapi.exception.GlobalExceptionHandler;
import com.example.predictiveapi.service.PredictionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PredictionController.class)
@Import(GlobalExceptionHandler.class)
class PredictionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PredictionService predictionService;

    @Test
    @DisplayName("POST /predict con payload válido debe responder 200")
    void shouldReturnPredictionForValidInput() throws Exception {
        PredictionRequest request = new PredictionRequest(
                "org-001",
                "2026-02",
                BigDecimal.valueOf(100.0),
                BigDecimal.valueOf(105.0)
        );

        PredictionResponse response = new PredictionResponse(
                "org-001",
                "2026-02",
                BigDecimal.valueOf(108.00),
                "HIGH",
                "Predicción generada correctamente"
        );

        when(predictionService.predict(any(PredictionRequest.class))).thenReturn(response);

        mockMvc.perform(post("/predict")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.organizationId").value("org-001"))
                .andExpect(jsonPath("$.period").value("2026-02"))
                .andExpect(jsonPath("$.predictedEmissions").value(108.0))
                .andExpect(jsonPath("$.riskLevel").value("HIGH"));
    }

    @Test
    @DisplayName("POST /predict con datos inválidos debe responder 400")
    void shouldReturn400ForInvalidData() throws Exception {
        PredictionRequest invalidRequest = new PredictionRequest(
                "org-001",
                "2026-02",
                BigDecimal.valueOf(-10.0),
                BigDecimal.valueOf(100.0)
        );

        mockMvc.perform(post("/predict")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validación de datos fallida"));

        verifyNoInteractions(predictionService);
    }

    @Test
    @DisplayName("POST /predict con JSON mal formado debe responder 400")
    void shouldReturn400ForMalformedJson() throws Exception {
        String malformedJson = "{\"organizationId\": \"org-001\", \"period\": \"2026-02\", \"currentEmissions\": }";

        mockMvc.perform(post("/predict")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(malformedJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("JSON inválido o campos no permitidos"));

        verifyNoInteractions(predictionService);
    }
}
