package com.hospital.hospitalManagementSystem.controllers;

import com.hospital.hospitalManagementSystem.dto.PatientResponseDto;
import com.hospital.hospitalManagementSystem.dto.AppointmentResponseDto;
import com.hospital.hospitalManagementSystem.services.PatientService;
import com.hospital.hospitalManagementSystem.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }
}