package com.test.employees.test.employess.service;


import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.test.employees.test.employess.dto.EmployeePatchDTO;

public interface EmployeeService {

    List<EmployeeResponseDTO> findAll();

    Page<EmployeeResponseDTO> findAll(Pageable pageable);

    Optional<EmployeeResponseDTO> findById(Long id);

    List<EmployeeResponseDTO> searchByName(String name);

    EmployeeResponseDTO save(EmployeeRequestDTO employee);

    List<EmployeeResponseDTO> saveAll(List<EmployeeRequestDTO> employees);

    EmployeeResponseDTO update(Long id, EmployeeRequestDTO employee);

    void delete(Long id);

    EmployeeResponseDTO patch(Long id, EmployeePatchDTO dto);
}