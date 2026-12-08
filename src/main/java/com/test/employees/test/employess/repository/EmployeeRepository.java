package com.test.employees.test.employess.repository;

import com.test.employees.test.employess.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
        SELECT e FROM Employee e
        WHERE LOWER(CONCAT(
            COALESCE(e.firstName, ''), ' ',
            COALESCE(e.middleName, ''), ' ',
            COALESCE(e.paternalLastName, ''), ' ',
            COALESCE(e.maternalLastName, '')
        )) LIKE LOWER(CONCAT('%', :name, '%'))
    """)
    List<Employee> searchByName(@Param("name") String name);

}