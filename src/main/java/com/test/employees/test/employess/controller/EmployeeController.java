package com.test.employees.test.employess.controller;


import com.test.employees.test.employess.dto.EmployeePatchDTO;
import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;
import com.test.employees.test.employess.exception.EmployeeNotFoundException;
import com.test.employees.test.employess.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.test.employees.test.employess.utils.ApiConstants;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @Operation(summary = ApiConstants.GET_ALL_SUMMARY, description = ApiConstants.GET_ALL_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = ApiConstants.GET_ALL_OK),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> findAll() {

        return ResponseEntity.ok(employeeService.findAll());
    }
    @Operation(
            summary = "Get employees with pagination",
            description = "Returns employees using pagination and sorting"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employees retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/page")
    public ResponseEntity<Page<EmployeeResponseDTO>> findAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(employeeService.findAll(pageable));
    }

    @Operation(summary = ApiConstants.GET_BY_ID_SUMMARY, description = ApiConstants.GET_BY_ID_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = ApiConstants.GET_BY_ID_OK),
            @ApiResponse(responseCode = "404", description = ApiConstants.GET_BY_ID_404),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> findById(@PathVariable Long id) {
        return employeeService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Operation(summary = ApiConstants.SEARCH_SUMMARY, description = ApiConstants.SEARCH_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = ApiConstants.SEARCH_OK),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDTO>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(employeeService.searchByName(name));
    }


    @Operation(summary = ApiConstants.CREATE_SUMMARY, description = ApiConstants.CREATE_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = ApiConstants.CREATE_OK),
            @ApiResponse(responseCode = "400", description = ApiConstants.CREATE_400),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> save(@Valid @RequestBody EmployeeRequestDTO employeeDTO) {
        EmployeeResponseDTO savedEmployee = employeeService.save(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }


    @Operation(summary = ApiConstants.CREATE_BATCH_SUMMARY, description = ApiConstants.CREATE_BATCH_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = ApiConstants.CREATE_BATCH_OK),
            @ApiResponse(responseCode = "400", description = ApiConstants.CREATE_400),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @PostMapping("/batch")
    public ResponseEntity<List<EmployeeResponseDTO>> saveAll(@RequestBody List<@Valid EmployeeRequestDTO> employees) {
        List<EmployeeResponseDTO> savedEmployees = employeeService.saveAll(employees);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployees);
    }


    @Operation(summary = ApiConstants.UPDATE_SUMMARY, description = ApiConstants.UPDATE_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = ApiConstants.UPDATE_OK),
            @ApiResponse(responseCode = "400", description = ApiConstants.CREATE_400),
            @ApiResponse(responseCode = "404", description = ApiConstants.GET_BY_ID_404),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id, @Valid @RequestBody EmployeeRequestDTO employeeDTO) {
        EmployeeResponseDTO updatedEmployee = employeeService.update(id, employeeDTO);
        return ResponseEntity.ok(updatedEmployee);
    }


    @Operation(
            summary = "Partially update an employee",
            description = "Updates only the fields provided"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employee updated successfully"),
            @ApiResponse(responseCode = "404", description = ApiConstants.GET_BY_ID_404),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> patch(
            @PathVariable Long id,
            @RequestBody EmployeePatchDTO employeeDTO) {

        return ResponseEntity.ok(employeeService.patch(id, employeeDTO));
    }

    @Operation(summary = ApiConstants.DELETE_SUMMARY, description = ApiConstants.DELETE_DESC)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = ApiConstants.DELETE_OK),
            @ApiResponse(responseCode = "404", description = ApiConstants.GET_BY_ID_404),
            @ApiResponse(responseCode = "500", description = ApiConstants.ERROR_500)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}