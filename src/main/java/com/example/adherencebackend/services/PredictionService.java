package com.example.adherencebackend.services;

// PredictionService.java
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

@Service
public class PredictionService {

    private final RestTemplate restTemplate;

    public PredictionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public double predictAdherence(Map<String, Object> patientData) {
        String url = "http://127.0.0.1:5000/predict";

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, patientData, Map.class);

        Object value = response.getBody().get("adherence_prediction");
        return Double.parseDouble(value.toString());
    }
}
