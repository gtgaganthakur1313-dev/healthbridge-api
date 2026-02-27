package com.healthbridge.healthbridge_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/health")
    public String check() {
        return "HealthBridge is UP and Running!";
    }
    
    /*@GetMapping("/api/v1/patients")
    public PatientResponse getExample() {
        return new PatientResponse(
            UUID.randomUUID(), 
            "John", 
            "Doe", 
            "john.doe@healthbridge.com"
        );
    }*/
}