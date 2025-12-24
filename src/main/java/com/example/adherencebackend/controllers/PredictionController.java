package com.example.adherencebackend.controllers;



import com.example.adherencebackend.entities.Patient;
import com.example.adherencebackend.repositories.PatientRepository;
import com.example.adherencebackend.services.PredictionService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/com/example/adherencebackend/api/mindmeter")
public class PredictionController {

    private final PredictionService predictionService;
    private final PatientRepository patientRepository;

    public PredictionController(PredictionService predictionService,
                                PatientRepository patientRepository) {
        this.predictionService = predictionService;
        this.patientRepository = patientRepository;
    }

    // 🔥 1. Prediction using request body (old behavior)
    @PostMapping("/predict")
    public Map<String, Object> predict(@RequestBody Map<String, Object> body) {

        double prediction = predictionService.predictAdherence(body);

        Map<String, Object> resp = new HashMap<>();
        resp.put("adherence", prediction);
        resp.put("status", "success");

        return resp;
    }

    // 🔥 2. NEW: Prediction based on patient ID from PostgreSQL
    @GetMapping("/predict/{id}")
    public Map<String, Object> predictFromPatient(@PathVariable Long id) {

        Patient p = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // Convert patient to model input format
        Map<String, Object> input = new HashMap<>();
        input.put("Age", p.getAge());
        input.put("Gender", p.getGender());
        input.put("Diagnosis", p.getDiagnosis());
        input.put("Symptom Severity (1-10)", p.getSymptomSeverity());
        input.put("Mood Score (1-10)", p.getMoodScore());
        input.put("Sleep Quality (1-10)", p.getSleepQuality());
        input.put("Physical Activity (hrs/week)", p.getPhysicalActivity());
        input.put("Medication", p.getMedication());
        input.put("Therapy Type", p.getTherapyType());
        input.put("Treatment Start Date", p.getTreatmentStartDate());
        input.put("Treatment Duration (weeks)", p.getTreatmentDuration());
        input.put("Stress Level (1-10)", p.getStressLevel());
        input.put("Outcome", p.getOutcome());
        input.put("AI-Detected Emotional State", p.getAiEmotionalState());

        // 🚀 Send patient data to the Python model
        double prediction = predictionService.predictAdherence(input);

        Map<String, Object> resp = new HashMap<>();
        resp.put("patientId", id);
        resp.put("adherence", prediction);
        resp.put("status", "success");

        return resp;
    }
}
