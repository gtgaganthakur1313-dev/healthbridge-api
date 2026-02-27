package com.healthbridge.healthbridge_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.healthbridge.healthbridge_api.dto.PatientRegistrationRequest;
import com.healthbridge.healthbridge_api.dto.PatientResponse;
import com.healthbridge.healthbridge_api.service.PatientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/patients") 
@RequiredArgsConstructor
public class PatientController {
	
	private final PatientService patientService;

    @GetMapping
    public List<PatientResponse> getAllPatients() {
        return patientService.getAllPatients();
    }
    
    @PostMapping
    public PatientResponse registerPatient(@Valid @RequestBody PatientRegistrationRequest request) {
        return patientService.createPatient(request);
    }
    
    @GetMapping("/search")
    public List<PatientResponse> search(@RequestParam String lastName) {
        return patientService.searchPatientsByLastName(lastName);
    }
    
}