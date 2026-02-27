package com.healthbridge.healthbridge_api.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthbridge.healthbridge_api.dto.PatientRegistrationRequest;
import com.healthbridge.healthbridge_api.dto.PatientResponse;
import com.healthbridge.healthbridge_api.service.PatientService;

@ExtendWith(MockitoExtension.class)
class PatientControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PatientService patientService;

    @InjectMocks
    private PatientController patientController;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        // Manually build MockMvc for this controller
        mockMvc = MockMvcBuilders.standaloneSetup(patientController).build();
    }

    @Test
    void registerPatient_ShouldReturn200_WhenRequestIsValid() throws Exception {
        PatientRegistrationRequest request = new PatientRegistrationRequest(
            "Jane", "Doe", "jane.doe@example.com", null);
        
        PatientResponse response = new PatientResponse();
        response.setId(UUID.randomUUID());
        response.setFirstName("Jane");

        when(patientService.createPatient(any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/patients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Jane"));
    }
}