package com.example.adherencebackend.services;



import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class MLService {

    private final RestTemplate restTemplate = new RestTemplate();

    // URL de ton API Flask
    private final String FLASK_URL = "http://127.0.0.1:5000/predict";

    public Map<String, Object> predict(Map<String, Object> features) {

        return restTemplate.postForObject(
                FLASK_URL,
                features,
                Map.class
        );
    }
}
