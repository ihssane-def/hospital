package com.example.adherencebackend.repositories;

import com.example.adherencebackend.entities.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query("SELECT d FROM Doctor d WHERE " +
            "LOWER(d.fullname) LIKE LOWER(:search) AND " +
            "LOWER(d.specialty) LIKE LOWER(:specialty)")
    Page<Doctor> searchDoctors(String search, String specialty, Pageable pageable);
}
