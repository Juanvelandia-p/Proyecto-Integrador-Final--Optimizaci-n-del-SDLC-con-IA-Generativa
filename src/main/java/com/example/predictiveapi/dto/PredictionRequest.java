package com.example.predictiveapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record PredictionRequest(
        @NotBlank(message = "organizationId es obligatorio")
        String organizationId,

        @NotBlank(message = "period es obligatorio")
        @Pattern(regexp = "^\\d{4}-(0[1-9]|1[0-2])$", message = "period debe tener formato YYYY-MM")
        String period,

        @NotNull(message = "currentEmissions es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "currentEmissions debe ser mayor que 0")
        BigDecimal currentEmissions,

        @NotNull(message = "threshold es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "threshold debe ser mayor que 0")
        BigDecimal threshold
) {
}
