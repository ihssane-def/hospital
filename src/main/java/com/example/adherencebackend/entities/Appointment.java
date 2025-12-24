package com.example.adherencebackend.entities;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long doctorId;
    private Long patientId;

    private String date;   // "2025-01-10"
    private String time;   // "10:00"

    private String status = "CONFIRMED";  // or PENDING / CANCELED
}
