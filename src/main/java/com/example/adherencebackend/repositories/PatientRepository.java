package com.example.adherencebackend.repositories;

import com.example.adherencebackend.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    long countByOutcome(String outcome);   // "Adherent", "Non-Adherent", "Improving", etc.

    @Query("SELECT AVG(CAST(p.adherence AS double)) FROM Patient p")
    Double findAverageAdherence();
}
