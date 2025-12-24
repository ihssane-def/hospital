package com.example.adherencebackend.controllers;

import com.example.adherencebackend.entities.Patient;
import com.example.adherencebackend.services.PatientService;
import com.example.adherencebackend.services.PredictionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/com/example/adherencebackend/api/doctor")
@RequiredArgsConstructor
@CrossOrigin("*")
public class DoctorDashboardController {

    private final PatientService patientService;
    private final PredictionService predictionService; // ✅ Inject service (pas controller)

    // 🔵 1) Liste des patients
    @GetMapping("/patients")
    public List<Patient> getPatients() {
        return patientService.getAll();
    }

    // 🔵 2) Info patient
    @GetMapping("/patient/{id}")
    public Patient getPatient(@PathVariable Long id) {
        return patientService.getById(id);
    }

    // 🔵 3) Prédiction IA pour un patient
    @GetMapping("/predict/{id}")
    public Map<String, Object> predictForPatient(@PathVariable Long id) {

        Patient p = patientService.getById(id);

        // Convertir l'entité en format attendu par le modèle ML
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
        input.put("Treatment Progress (1-10)", p.getTreatmentProgress());

        // Appeler le modèle ML via le PredictionService
        double prediction = predictionService.predictAdherence(input);

        Map<String, Object> resp = new HashMap<>();
        resp.put("patientId", id);
        resp.put("adherence", prediction);
        resp.put("status", "success");

        return resp;
    }

    // 🔵 4) Dashboard stats
    @GetMapping("/stats")
    public Map<String, Object> getStats() {

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPatients", patientService.getAll().size());
        stats.put("avgAdherence", 78.5);
        stats.put("highRiskPatients", 3);
        stats.put("avgMood", 6.4);

        return stats;
    }
}
