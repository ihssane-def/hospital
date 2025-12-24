package com.example.adherencebackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummaryDto {
    private long totalPatients;
    private double averageAdherence;
    private long adherentCount;
    private long nonAdherentCount;
    private long improvingCount;
}
