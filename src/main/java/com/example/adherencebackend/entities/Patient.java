package com.example.adherencebackend.entities;




import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB internal ID

    private Integer patientId;
    private String fullName;
    private Integer age;

    private String gender;
    private String diagnosis;

    @Column(name="symptom_severity")
    private Integer symptomSeverity;

    @Column(name="mood_score")
    private Integer moodScore;

    @Column(name="sleep_quality")
    private Integer sleepQuality;

    @Column(name="physical_activity")
    private Integer physicalActivity;

    private String medication;

    @Column(name="therapy_type")
    private String therapyType;

    @Column(name="treatment_start_date")
    private String treatmentStartDate;

    @Column(name="treatment_duration")
    private Integer treatmentDuration;

    @Column(name="stress_level")
    private Integer stressLevel;

    private String outcome;

    @Column(name="treatment_progress")
    private Integer treatmentProgress;

    @Column(name="ai_emotional_state")
    private String aiEmotionalState;

    @Column(name="adherence_percentage")
    private String adherence; // example: "87%"
}
