package com.example.predictiveapi.exception;

public class PredictionProcessingException extends RuntimeException {

    public PredictionProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
