package com.test.employees.test.employess.service;

import com.test.employees.test.employess.dto.EmployeePatchDTO;
import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;
import com.test.employees.test.employess.exception.EmployeeNotFoundException;
import com.test.employees.test.employess.mapper.EmployeeMapper;
import com.test.employees.test.employess.model.Employee;
import com.test.employees.test.employess.repository.EmployeeRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            EmployeeMapper employeeMapper) {

        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDTO> findAll(Pageable pageable) {

        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeeResponseDTO> findById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponseDTO);

    }


    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> searchByName(String name) {

        if (name == null || name.isBlank()) {
            return List.of();
        }

        return employeeRepository.searchByName(name.trim())
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }

    @Override
    public EmployeeResponseDTO save(EmployeeRequestDTO dto) {
        Employee employee = employeeMapper.toEntity(dto);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponseDTO(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDTO> saveAll(List<EmployeeRequestDTO> employees) {
        List<Employee> entities = employees.stream()
                .map(employeeMapper::toEntity)
                .toList();

        return employeeRepository.saveAll(entities)
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }

    @Override
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        existingEmployee.setFirstName(dto.getFirstName());
        existingEmployee.setMiddleName(dto.getMiddleName());
        existingEmployee.setPaternalLastName(dto.getPaternalLastName());
        existingEmployee.setMaternalLastName(dto.getMaternalLastName());
        existingEmployee.setAge(dto.getAge());
        existingEmployee.setGender(dto.getGender());
        existingEmployee.setBirthDate(dto.getBirthDate());
        existingEmployee.setPosition(dto.getPosition());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return employeeMapper.toResponseDTO(updatedEmployee);
    }

    @Override
    public EmployeeResponseDTO patch(Long id, EmployeePatchDTO dto) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        if (dto.getFirstName() != null) {
            existingEmployee.setFirstName(dto.getFirstName());
        }

        if (dto.getMiddleName() != null) {
            existingEmployee.setMiddleName(dto.getMiddleName());
        }

        if (dto.getPaternalLastName() != null) {
            existingEmployee.setPaternalLastName(dto.getPaternalLastName());
        }

        if (dto.getMaternalLastName() != null) {
            existingEmployee.setMaternalLastName(dto.getMaternalLastName());
        }

        if (dto.getAge() != null) {
            existingEmployee.setAge(dto.getAge());
        }

        if (dto.getGender() != null) {
            existingEmployee.setGender(dto.getGender());
        }

        if (dto.getBirthDate() != null) {
            existingEmployee.setBirthDate(dto.getBirthDate());
        }

        if (dto.getPosition() != null) {
            existingEmployee.setPosition(dto.getPosition());
        }

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return employeeMapper.toResponseDTO(updatedEmployee);
    }

    @Override
    public void delete(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        employeeRepository.delete(employee);
    }


}