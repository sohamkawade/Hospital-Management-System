package com.hospital.hospitalManagementSystem.repositories;

import com.hospital.hospitalManagementSystem.dto.BloodGroupCountResponseModel;
import com.hospital.hospitalManagementSystem.models.Patient;
import com.hospital.hospitalManagementSystem.models.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    Optional<Patient> findByEmail(String email);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup=?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate")  LocalDate birthDate);

    // this is a projection and its not work with native query
    @Query("SELECT new com.hospital.hospitalManagementSystem.dto.BloodGroupCountResponseModel(p.bloodGroup, COUNT(p)) FROM Patient p GROUP BY p.bloodGroup")
//    List<Object[]> countEachBloodGroupType();
    List<BloodGroupCountResponseModel> countPatientsByBloodGroup();


//    @Query(value = "SELECT * FROM patients",nativeQuery = true)
//    List<Patient> findAllPatients();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name=:name WHERE p.id=:id")
    int updateNameWithId(@Param("name") String name, @Param("id") long id);


    // pagination
    @Query(value = "SELECT * FROM patients",nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();

}
