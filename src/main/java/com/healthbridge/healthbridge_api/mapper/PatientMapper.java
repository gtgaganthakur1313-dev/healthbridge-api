package com.healthbridge.healthbridge_api.mapper;

import org.mapstruct.Mapper;

import com.healthbridge.healthbridge_api.dto.PatientRegistrationRequest;
import com.healthbridge.healthbridge_api.dto.PatientResponse;
import com.healthbridge.healthbridge_api.model.Patient;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    Patient toEntity(PatientRegistrationRequest request);

    PatientResponse toResponse(Patient patient);
}