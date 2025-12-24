package com.example.adherencebackend.controllers;

import com.example.adherencebackend.entities.Appointment;
import com.example.adherencebackend.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService service;

    // -------------------------
    // 📌 BOOK APPOINTMENT
    // -------------------------
    @PostMapping
    public Appointment create(@RequestBody Appointment appt) {
        return service.create(appt);
    }

    // -------------------------
    // 📌 GET BY PATIENT
    // -------------------------
    @GetMapping("/patient/{id}")
    public List<Appointment> getByPatient(@PathVariable Long id) {
        return service.getByPatient(id);
    }

    // -------------------------
    // 📌 GET BY DOCTOR
    // -------------------------
    @GetMapping("/doctor/{id}")
    public List<Appointment> getByDoctor(@PathVariable Long id) {
        return service.getByDoctor(id);
    }

    // -------------------------
    // 📌 GET ALL
    // -------------------------
    @GetMapping
    public List<Appointment> getAll() {
        return service.getAll();
    }
}
