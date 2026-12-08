package com.test.employees.test.employess.mapper;

import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;
import com.test.employees.test.employess.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {


    public Employee toEntity(EmployeeRequestDTO dto) {

        return Employee.builder()
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .paternalLastName(dto.getPaternalLastName())
                .maternalLastName(dto.getMaternalLastName())
                .age(dto.getAge())
                .gender(dto.getGender())
                .birthDate(dto.getBirthDate())
                .position(dto.getPosition())
                .build();
    }


    public EmployeeResponseDTO toResponseDTO(Employee employee) {

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getMiddleName(),
                employee.getPaternalLastName(),
                employee.getMaternalLastName(),
                employee.getAge(),
                employee.getGender(),
                employee.getBirthDate(),
                employee.getPosition(),
                employee.getCreatedAt(),
                employee.getActive()
        );
    }
}
