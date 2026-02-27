package com.healthbridge.healthbridge_api.repository;

import com.healthbridge.healthbridge_api.constant.PatientStatus;
import com.healthbridge.healthbridge_api.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    
    Optional<Patient> findByEmail(String email);
    List<Patient> findAllByStatus(PatientStatus status);
 // This will find patients whose last name contains the string, regardless of case
    List<Patient> findAllByLastNameContainingIgnoreCaseAndStatus(String lastName, PatientStatus status);
}