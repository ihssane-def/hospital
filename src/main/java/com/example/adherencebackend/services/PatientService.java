package com.example.adherencebackend.services;

import com.example.adherencebackend.dto.DashboardSummaryDto;
import com.example.adherencebackend.entities.Patient;
import com.example.adherencebackend.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repo;

    public List<Patient> getAll() {
        return repo.findAll();
    }

    public Patient getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + id));
    }

    public Patient create(Patient p) {
        return repo.save(p);
    }

    public Patient update(Long id, Patient updated) {
        Patient p = getById(id);

        p.setPatientId(updated.getPatientId());
        p.setAge(updated.getAge());
        p.setGender(updated.getGender());
        p.setDiagnosis(updated.getDiagnosis());
        p.setSymptomSeverity(updated.getSymptomSeverity());
        p.setMoodScore(updated.getMoodScore());
        p.setSleepQuality(updated.getSleepQuality());
        p.setPhysicalActivity(updated.getPhysicalActivity());
        p.setMedication(updated.getMedication());
        p.setTherapyType(updated.getTherapyType());
        p.setTreatmentStartDate(updated.getTreatmentStartDate());
        p.setTreatmentDuration(updated.getTreatmentDuration());
        p.setStressLevel(updated.getStressLevel());
        p.setOutcome(updated.getOutcome());
        p.setTreatmentProgress(updated.getTreatmentProgress());
        p.setAiEmotionalState(updated.getAiEmotionalState());
        p.setAdherence(updated.getAdherence());

        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public DashboardSummaryDto getDashboardSummary() {
        long totalPatients = repo.count();
        long adherent = repo.countByOutcome("Adherent");
        long nonAdherent = repo.countByOutcome("Non-Adherent");
        long improving = repo.countByOutcome("Improving");

        Double avgAdherence = repo.findAverageAdherence();
        double avg = (avgAdherence != null) ? avgAdherence : 0.0;

        return new DashboardSummaryDto(
                totalPatients,
                avg,
                adherent,
                nonAdherent,
                improving
        );
    }
}
