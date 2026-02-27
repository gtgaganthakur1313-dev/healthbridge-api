package com.healthbridge.healthbridge_api.service;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.healthbridge.healthbridge_api.dto.PatientRegistrationRequest;
import com.healthbridge.healthbridge_api.exception.PatientAlreadyExistsException;
import com.healthbridge.healthbridge_api.mapper.PatientMapper;
import com.healthbridge.healthbridge_api.model.Patient;
import com.healthbridge.healthbridge_api.repository.PatientRepository;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.never;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientService patientService;

    @Test
    void createPatient_ShouldThrowException_WhenEmailAlreadyExists() {
        // Arrange
        PatientRegistrationRequest request = new PatientRegistrationRequest();
        request.setEmail("test@example.com");
        
        when(patientRepository.findByEmail("test@example.com"))
            .thenReturn(Optional.of(new Patient()));

        // Act & Assert
        assertThrows(PatientAlreadyExistsException.class, () -> {
            patientService.createPatient(request);
        });
        
        // Verify repository was called but save was NEVER called
        verify(patientRepository, times(1)).findByEmail(anyString());
        verify(patientRepository, never()).save(any());
    }
}