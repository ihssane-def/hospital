package com.example.adherencebackend.services;

import com.example.adherencebackend.entities.Appointment;
import com.example.adherencebackend.repositories.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repo;

    public Appointment create(Appointment appt) {
        return repo.save(appt);
    }

    public List<Appointment> getByPatient(Long id) {
        return repo.findByPatientId(id);
    }

    public List<Appointment> getByDoctor(Long id) {
        return repo.findByDoctorId(id);
    }

    public List<Appointment> getAll() {
        return repo.findAll();
    }
}
