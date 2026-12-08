package com.test.employees.test.employess.service;


import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    List<EmployeeResponseDTO> findAll();

    Optional<EmployeeResponseDTO> findById(Long id);

    List<EmployeeResponseDTO> searchByName(String name);

    EmployeeResponseDTO save(EmployeeRequestDTO employee);

    List<EmployeeResponseDTO> saveAll(List<EmployeeRequestDTO> employees);

    EmployeeResponseDTO update(Long id, EmployeeRequestDTO employee);

    void delete(Long id);
}