package com.hospital.hospitalManagementSystem.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(nullable = false,length = 100)
    private String reason;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(name="patient_id", nullable = false) // patient is required and not nullable
    private Patient patient;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(name="doctor_id", nullable = false)
    private Doctor doctor;
}

