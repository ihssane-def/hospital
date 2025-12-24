package com.example.adherencebackend.dto;

// AdherenceRequest.java
import lombok.Data;

@Data
public class AdherenceRequest {
    private int age;
    private String gender;
    private String diagnosis;
    private int symptomSeverity;
    private int moodScore;
    private int sleepQuality;
    private int physicalActivity;
    private String medication;
    private String therapyType;
    private String treatmentStartDate; // "2024-05-11"
    private int treatmentDuration;
    private int stressLevel;
    private String outcome;
    private int treatmentProgress;
    private String aiDetectedEmotionalState;
}
