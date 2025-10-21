package com.hospital.hospitalManagementSystem.dto;

import com.hospital.hospitalManagementSystem.models.type.BloodGroupType;
import lombok.Data;
import java.time.LocalDate;
import java.time.Instant;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
    private String email;
    private Instant createdAt;
    private Instant updatedAt;
    private InsuranceResponseDto insurance;
}
