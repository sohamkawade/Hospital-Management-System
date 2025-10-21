package com.hospital.hospitalManagementSystem.services;

import com.hospital.hospitalManagementSystem.models.Insurance;
import com.hospital.hospitalManagementSystem.models.Patient;
import com.hospital.hospitalManagementSystem.repositories.InsuranceRepository;
import com.hospital.hospitalManagementSystem.repositories.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(()->
                new EntityNotFoundException("Patient with id: " + patientId + " not found"));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirectional consistency maintained
        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(()->
                new EntityNotFoundException("Patient with id: " + patientId + " not found"));
        patient.setInsurance(null);
        return patient;
    }

}

