package com.healthbridge.healthbridge_api.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.healthbridge.healthbridge_api.constant.PatientStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponse {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private PatientStatus status;
}