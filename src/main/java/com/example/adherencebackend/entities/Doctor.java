package com.example.adherencebackend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Doctor {
    @Id
    @GeneratedValue
    private Long id;

    private String fullname;
    private String specialty;

    @OneToOne
    private AppUser account;
}
