package com.hospital.hospitalManagementSystem;

import com.hospital.hospitalManagementSystem.models.Patient;
import com.hospital.hospitalManagementSystem.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest(classes = HospitalManagementSystemApplication.class)
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository(){
        List<Patient> patients = patientRepository.findAllPatientWithAppointment();
        System.out.println(patients);
    }

    @Test
    public void testTransactionMethods() {

//        Patient patient = patientRepository.findByName("Soham");

//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(
//                LocalDate.of(2005, 06, 13),
//                "sneha@gmail.com"
//        );

//        List<Patient> patientList =patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

//        List<Patient> patientList =patientRepository.findByBornAfterDate(LocalDate.of(2003,01,01));
//
//        for (Patient p : patientList) {
//            System.out.println("User:"+p);
//        }

//        List<Object []> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for (Object[] bg : bloodGroupList) {
//            System.out.println(bg[0]+" "+bg[1]);
//        }

//        List<Patient> patients = patientRepository.findAllPatients();
//        for (Patient p : patients) {
//            System.out.println(p);
//        }

//        int rowUpdated = patientRepository.updateNameWithId("Tushar Nikam",102);
//        System.out.println(rowUpdated);


//        List<BloodGroupCountResponseModel> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for (BloodGroupCountResponseModel bg : bloodGroupList) {
//            System.out.println(bg);
//        }

        Page<Patient> patients = patientRepository.findAllPatients(PageRequest.of(0, 1));
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
}
