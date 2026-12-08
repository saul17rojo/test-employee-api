package com.test.employees.test.employess.controller;

// DTOs
import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;

// Service
import com.test.employees.test.employess.service.EmployeeService;

// Jackson
//import com.fasterxml.jackson.databind.ObjectMapper;

// JUnit
import org.junit.jupiter.api.Test;

// Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

// Java
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// Mockito
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

// MockMvc
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

//DELETE
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

import static org.mockito.Mockito.doThrow;
import com.test.employees.test.employess.exception.EmployeeNotFoundException;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

 //   @Autowired
 //   private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService employeeService;


    // TEST 1: GET ALL EMPLOYEES
    @Test
    void findAllShouldReturnEmployees() throws Exception {

        EmployeeResponseDTO employee = new EmployeeResponseDTO();
        employee.setId(1L);
        employee.setFirstName("Saul");

        when(employeeService.findAll())
                .thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Saul"));
    }


    // TEST 2: GET EMPLOYEE BY ID
    @Test
    void findByIdShouldReturnEmployeeWhenExists() throws Exception {

        Long id = 1L;

        EmployeeResponseDTO employee = new EmployeeResponseDTO();
        employee.setId(id);
        employee.setFirstName("Saul");

        when(employeeService.findById(id))
                .thenReturn(Optional.of(employee));

        mockMvc.perform(get("/api/employees/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Saul"));
    }


    // TEST 3: GET EMPLOYEE NOT FOUND
    @Test
    void findByIdShouldReturn404WhenEmployeeDoesNotExist()
            throws Exception {

        Long id = 999L;

        when(employeeService.findById(id))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/employees/{id}", id))
                .andExpect(status().isNotFound());
    }


    // TEST 4: POST CREATE EMPLOYEE
    @Test
    void saveShouldCreateEmployee() throws Exception {

        EmployeeResponseDTO response = new EmployeeResponseDTO();

        response.setId(1L);
        response.setFirstName("Saul");
        response.setPaternalLastName("Rojo");

        when(employeeService.save(any(EmployeeRequestDTO.class)))
                .thenReturn(response);

        String json = """
            {
                "firstName": "Saul",
                "paternalLastName": "Rojo",
                "age": 30,
                "gender": "M",
                "birthDate": "15-01-1996",
                "position": "Developer"
            }
            """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Saul"));
    }


    //POST  DATA INVALIDOS
    @Test
    void saveShouldReturn400WhenRequestIsInvalid() throws Exception {

        String json = """
            {
                "firstName": "",
                "paternalLastName": "Rojo",
                "age": 30,
                "gender": "M",
                "birthDate": "15-01-1996",
                "position": "Developer"
            }
            """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }


    //TEST PUT
    @Test
    void updateShouldUpdateEmployee() throws Exception {

        Long id = 1L;

        EmployeeResponseDTO response = new EmployeeResponseDTO();
        response.setId(id);
        response.setFirstName("Saul");
        response.setPaternalLastName("Rojo");
        response.setPosition("Senior Developer");

        when(employeeService.update(
                org.mockito.ArgumentMatchers.eq(id),
                any(EmployeeRequestDTO.class)
        )).thenReturn(response);

        String json = """
            {
                "firstName": "Saul",
                "paternalLastName": "Rojo",
                "age": 30,
                "gender": "M",
                "birthDate": "15-01-1996",
                "position": "Developer"
            }
            """;

        mockMvc.perform(put("/api/employees/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Saul"))
                .andExpect(jsonPath("$.position").value("Senior Developer"));
    }


    //TEST DELETE
    @Test
    void deleteShouldReturn204WhenEmployeeIsDeleted() throws Exception {

        Long id = 1L;

        doNothing().when(employeeService).delete(id);

        mockMvc.perform(delete("/api/employees/{id}", id))
                .andExpect(status().isNoContent());

        verify(employeeService).delete(id);
    }

    //TEST DELETE NO EXIST

    @Test
    void deleteShouldReturn404WhenEmployeeDoesNotExist() throws Exception {

        Long id = 999L;

        doThrow(new EmployeeNotFoundException(id))
                .when(employeeService).delete(id);

        mockMvc.perform(delete("/api/employees/{id}", id))
                .andExpect(status().isNotFound());
    }


    //T4EST  search
    @Test
    void searchShouldReturnEmployeesWhenNameExists() throws Exception {

        EmployeeResponseDTO response = new EmployeeResponseDTO();
        response.setId(1L);
        response.setFirstName("Saul");
        response.setPaternalLastName("Rojo");

        when(employeeService.searchByName("Saul"))
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/employees/search")
                        .param("name", "Saul"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Saul"));
    }

    //TEST SIN RESULT

    @Test
    void searchShouldReturnEmptyListWhenNoEmployeesFound() throws Exception {

        when(employeeService.searchByName("Inexistente"))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/employees/search")
                        .param("name", "Inexistente"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    //TEST NOMBRE VACIOS
    @Test
    void searchShouldReturnEmptyListWhenNameIsBlank() throws Exception {

        when(employeeService.searchByName(""))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/employees/search")
                        .param("name", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }



}
