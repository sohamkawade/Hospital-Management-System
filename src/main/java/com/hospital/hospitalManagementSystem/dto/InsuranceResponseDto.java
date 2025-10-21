package com.hospital.hospitalManagementSystem.dto;

import lombok.Data;
import java.time.Instant;
import java.time.LocalDate;

@Data
public class InsuranceResponseDto {
    private Long id;
    private String policyNumber;
    private String provider;
    private LocalDate validUntil;
    private Instant createdAt;
}


