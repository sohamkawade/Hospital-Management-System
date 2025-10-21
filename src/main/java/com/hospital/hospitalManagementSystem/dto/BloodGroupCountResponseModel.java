package com.hospital.hospitalManagementSystem.dto;

import com.hospital.hospitalManagementSystem.models.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseModel {
    private BloodGroupType bloodGroupType;
    private Long count;
}
