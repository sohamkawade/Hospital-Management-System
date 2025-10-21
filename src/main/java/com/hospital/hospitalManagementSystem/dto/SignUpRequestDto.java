package com.hospital.hospitalManagementSystem.dto;

import com.hospital.hospitalManagementSystem.models.type.RoleType;
import com.hospital.hospitalManagementSystem.models.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDto {
    private String username;
    private String password;
    private String name;
    private String email; // Add email field

    private Set<RoleType> roles = new HashSet<>();

    private LocalDate birthDate;
    private String gender;
    private BloodGroupType bloodGroup;

    private String policyNumber;
    private String insuranceProvider;
    private LocalDate insuranceValidUntil;

    // Doctor fields
    private String specialization;
}
