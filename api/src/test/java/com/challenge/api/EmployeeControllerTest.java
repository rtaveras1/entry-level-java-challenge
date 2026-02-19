package com.challenge.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.challenge.api.service.EmployeeService;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ShouldReturnOk() throws Exception {
        mockMvc.perform(get("/api/v1/employee")).andExpect(status().isOk());
    }

    @Test
    void getEmployeeByUuid_ShouldReturn404_WhenNotFound() throws Exception {
        UUID randomUuid = UUID.randomUUID();

        // Tell the mock service to return empty for this specific UUID
        Mockito.when(employeeService.getByUuid(randomUuid)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/employee/" + randomUuid)).andExpect(status().isNotFound());
    }

    @Test
    void createEmployee_ShouldReturnCreated() throws Exception {
        String employeeJson = "{\"firstName\":\"Jane\", \"lastName\":\"Doe\", \"email\":\"jane.doe@example.com\"}";

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employeeJson))
                .andExpect(status().isCreated());
    }
}
