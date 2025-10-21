package com.hospital.hospitalManagementSystem;

import com.hospital.hospitalManagementSystem.models.Appointment;
import com.hospital.hospitalManagementSystem.models.Insurance;
import com.hospital.hospitalManagementSystem.models.Patient;
import com.hospital.hospitalManagementSystem.services.AppointmentService;
import com.hospital.hospitalManagementSystem.services.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
@RequiredArgsConstructor
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC134")
                .provider("HDFC")
                .validUntil(LocalDate.of(2028,12,31))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 2L);
        System.out.println(patient);

        var newPatient = insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }

//    @Test
//    public void testCreateAppointment() {
//        Appointment appointment = Appointment.builder()
//                .appointmentTime(LocalDateTime.of(2025,10,25,14,0,0))
//                .reason("Regular health checkup")
//                .build();
//        Appointment newAppointment = appointmentService.createAppointment(appointment,2L,1L);
//        System.out.println(newAppointment);
//
//        var updatedAppointment = appointmentService.reassignAppointment(newAppointment.getId(), 3l);
//        System.out.println(updatedAppointment);
//    }
}

