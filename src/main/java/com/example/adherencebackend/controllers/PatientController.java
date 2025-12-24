package com.example.adherencebackend.controllers;

import com.example.adherencebackend.dto.DashboardSummaryDto;
import com.example.adherencebackend.entities.Patient;
import com.example.adherencebackend.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService service;

    // GET ALL PATIENTS
    @GetMapping
    public List<Patient> getAll() {
        return service.getAll();
    }

    // GET ONE PATIENT
    @GetMapping("/{id}")
    public Patient getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    // ADD PATIENT
    @PostMapping("/add")
    public Patient create(@RequestBody Patient p) {
        return service.create(p);
    }

    // UPDATE PATIENT
    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient p) {
        return service.update(id, p);
    }

    // DELETE PATIENT
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // DASHBOARD SUMMARY
    @GetMapping("/dashboard/summary")
    public DashboardSummaryDto getDashboardSummary() {
        return service.getDashboardSummary();
    }
}
