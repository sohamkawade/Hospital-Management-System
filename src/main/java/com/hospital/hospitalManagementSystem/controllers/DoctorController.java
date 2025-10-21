package com.hospital.hospitalManagementSystem.controllers;

import com.hospital.hospitalManagementSystem.dto.AppointmentResponseDto;
import com.hospital.hospitalManagementSystem.dto.DoctorResponseDto;
import com.hospital.hospitalManagementSystem.models.User;
import com.hospital.hospitalManagementSystem.services.AppointmentService;
import com.hospital.hospitalManagementSystem.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentsOfDoctor() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(appointmentService.getAllAppointmentsOfDoctor(user.getId()));
    }

    @GetMapping("/profile")
    public ResponseEntity<DoctorResponseDto> getDoctorProfile() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(doctorService.getDoctorById(user.getId()));
    }

}