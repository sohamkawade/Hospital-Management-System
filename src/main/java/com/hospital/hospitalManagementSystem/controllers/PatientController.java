package com.hospital.hospitalManagementSystem.controllers;

import com.hospital.hospitalManagementSystem.dto.AppointmentResponseDto;
import com.hospital.hospitalManagementSystem.dto.CreateAppointmentRequestDto;
import com.hospital.hospitalManagementSystem.dto.PatientResponseDto;
import com.hospital.hospitalManagementSystem.dto.InsuranceResponseDto;
import com.hospital.hospitalManagementSystem.services.AppointmentService;
import com.hospital.hospitalManagementSystem.services.PatientService;
import com.hospital.hospitalManagementSystem.services.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor

public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;
    private final InsuranceService insuranceService;
    private final ModelMapper modelMapper;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@RequestBody CreateAppointmentRequestDto createAppointmentRequestDto) {
        // Get current user's patient ID automatically
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        com.hospital.hospitalManagementSystem.models.User user = (com.hospital.hospitalManagementSystem.models.User) auth.getPrincipal();
        createAppointmentRequestDto.setPatientId(user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(createAppointmentRequestDto));
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getPatientAppointments() {
        // Get current user's appointments
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        com.hospital.hospitalManagementSystem.models.User user = (com.hospital.hospitalManagementSystem.models.User) auth.getPrincipal();
        return ResponseEntity.ok(appointmentService.getPatientAppointments(user.getId()));
    }

    @GetMapping("/profile")
    public ResponseEntity<PatientResponseDto> getPatientProfile() {
        // Get current user's patient profile
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        com.hospital.hospitalManagementSystem.models.User user = (com.hospital.hospitalManagementSystem.models.User) auth.getPrincipal();
        return ResponseEntity.ok(patientService.getPatientById(user.getId()));
    }

    @GetMapping("/insurance")
    public ResponseEntity<InsuranceResponseDto> getPatientInsurance() {
        // Get current user's insurance
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        com.hospital.hospitalManagementSystem.models.User user = (com.hospital.hospitalManagementSystem.models.User) auth.getPrincipal();
        
        // Get patient entity directly from repository
        com.hospital.hospitalManagementSystem.models.Patient patient = patientService.getPatientEntityById(user.getId());
        if (patient.getInsurance() != null) {
            return ResponseEntity.ok(modelMapper.map(patient.getInsurance(), InsuranceResponseDto.class));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/insurance")
    public ResponseEntity<InsuranceResponseDto> addPatientInsurance(@RequestBody com.hospital.hospitalManagementSystem.models.Insurance insurance) {
        // Get current user's patient ID automatically
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        com.hospital.hospitalManagementSystem.models.User user = (com.hospital.hospitalManagementSystem.models.User) auth.getPrincipal();
        
        com.hospital.hospitalManagementSystem.models.Patient patient = insuranceService.assignInsuranceToPatient(insurance, user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(modelMapper.map(patient.getInsurance(), InsuranceResponseDto.class));
    }

}
