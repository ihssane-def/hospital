package com.example.adherencebackend.controllers;

import com.example.adherencebackend.entities.AppUser;
import com.example.adherencebackend.entities.Doctor;
import com.example.adherencebackend.entities.Role;
import com.example.adherencebackend.repositories.DoctorRepository;
import com.example.adherencebackend.repositories.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctors")
@CrossOrigin("*")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;          // ➤ ajouté
    private final PasswordEncoder passwordEncoder;        // ➤ ajouté

    // ------------------------------------------------------
    // 1) ADD DOCTOR  (Flutter calls /doctors/add)
    // ------------------------------------------------------
    @PostMapping("/add")
    public Doctor addDoctor(@RequestBody DoctorRequest req) {

        // 1. Create account (AppUser)
        AppUser account = new AppUser();
        account.setUsername(req.username);
        account.setPassword(passwordEncoder.encode(req.password));
        account.setRole(Role.DOCTOR);
        account = userRepository.save(account);

        // 2. Create doctor entity
        Doctor doctor = new Doctor();
        doctor.setFullname(req.fullname);
        doctor.setSpecialty(req.specialty);
        doctor.setAccount(account);

        return doctorRepository.save(doctor);
    }

    @Data
    static class DoctorRequest {
        public String username;
        public String password;
        public String fullname;
        public String specialty;
    }

    // ------------------------------------------------------
    // 2) GET doctors (search, filter, pagination)
    // ------------------------------------------------------
    @GetMapping
    public Page<Doctor> getDoctors(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "") String specialty,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size
    ) {
        return doctorRepository.searchDoctors(
                "%" + search.trim() + "%",
                "%" + specialty.trim() + "%",
                PageRequest.of(page, size)
        );
    }

    // ------------------------------------------------------
    // 3) DELETE doctor
    // ------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id) {
        if (!doctorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        doctorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ------------------------------------------------------
    // 4) UPDATE doctor
    // ------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor
    ) {
        Doctor d = doctorRepository.findById(id).orElse(null);

        if (d == null) {
            return ResponseEntity.notFound().build();
        }

        d.setFullname(doctor.getFullname());
        d.setSpecialty(doctor.getSpecialty());

        Doctor saved = doctorRepository.save(d);
        return ResponseEntity.ok(saved);
    }
}
