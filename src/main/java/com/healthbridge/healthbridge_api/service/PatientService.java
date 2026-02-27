package com.healthbridge.healthbridge_api.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.healthbridge.healthbridge_api.constant.PatientStatus;
import com.healthbridge.healthbridge_api.dto.PatientRegistrationRequest;
import com.healthbridge.healthbridge_api.dto.PatientResponse;
import com.healthbridge.healthbridge_api.model.Patient;
import com.healthbridge.healthbridge_api.repository.PatientRepository;
import com.healthbridge.healthbridge_api.exception.PatientAlreadyExistsException;
import com.healthbridge.healthbridge_api.exception.PatientNotFoundException;
import com.healthbridge.healthbridge_api.mapper.PatientMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // 1. Import Slf4j

@Service
@RequiredArgsConstructor
@Slf4j // 2. Add Annotation
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientResponse createPatient(PatientRegistrationRequest request) {
        log.info("Request to register patient with email: {}", request.getEmail());

        patientRepository.findByEmail(request.getEmail())
            .ifPresent(existingPatient -> {
                log.warn("Registration failed: Email {} already exists", request.getEmail());
                throw new PatientAlreadyExistsException("Patient with email " + request.getEmail() + " already registered.");
            });

        Patient patient = patientMapper.toEntity(request);
        Patient savedPatient = patientRepository.save(patient);
        
        log.info("Successfully created patient with ID: {}", savedPatient.getId());
        return patientMapper.toResponse(savedPatient);
    }
    
    public List<PatientResponse> getAllPatients() {
        log.debug("Fetching all active patients");
        return patientRepository.findAllByStatus(PatientStatus.ACTIVE) 
                .stream()                 
                .map(patientMapper::toResponse)
                .toList();                
    }

    public void softDeletePatient(UUID id) {
        log.info("Attempting to soft delete patient ID: {}", id);
        
        Patient patient = patientRepository.findById(id)
            .orElseThrow(() -> {
                log.error("Soft delete failed: Patient ID {} not found", id);
                return new PatientNotFoundException("Patient not found");
            });
        
        patient.setStatus(PatientStatus.INACTIVE);
        patientRepository.save(patient);
        log.info("Successfully deactivated patient ID: {}", id);
    }
    
    public List<PatientResponse> searchPatientsByLastName(String lastName) {
        log.info("Searching for active patients with last name containing: {}", lastName);
        return patientRepository.findAllByLastNameContainingIgnoreCaseAndStatus(lastName, PatientStatus.ACTIVE)
                .stream()
                .map(patientMapper::toResponse)
                .toList();
    }
}