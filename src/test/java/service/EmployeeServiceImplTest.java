package service;



import com.test.employees.test.employess.dto.EmployeeRequestDTO;
import com.test.employees.test.employess.dto.EmployeeResponseDTO;
import com.test.employees.test.employess.dto.EmployeePatchDTO;
import com.test.employees.test.employess.exception.EmployeeNotFoundException;
import com.test.employees.test.employess.mapper.EmployeeMapper;
import com.test.employees.test.employess.model.Employee;
import com.test.employees.test.employess.repository.EmployeeRepository;

import com.test.employees.test.employess.service.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void findAllShouldReturnEmployees() {


        Employee employee = new Employee();
        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        when(employeeMapper.toResponseDTO(employee))
                .thenReturn(responseDTO);


        List<EmployeeResponseDTO> result =
                employeeService.findAll();


        assertEquals(1, result.size());

        verify(employeeRepository, times(1)).findAll();
    }

 //TEST 2
    @Test
    void saveShouldReturnSavedEmployee() {

        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO();

        requestDTO.setFirstName("Saul");
        requestDTO.setPaternalLastName("Rojo");
        requestDTO.setAge(30);
        requestDTO.setGender("H");

        Employee employee = new Employee();
        Employee savedEmployee = new Employee();

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeMapper.toEntity(requestDTO))
                .thenReturn(employee);

        when(employeeRepository.save(employee))
                .thenReturn(savedEmployee);

        when(employeeMapper.toResponseDTO(savedEmployee))
                .thenReturn(responseDTO);


        EmployeeResponseDTO result = employeeService.save(requestDTO);


        assertNotNull(result);

        assertEquals(responseDTO, result);

        verify(employeeMapper, times(1)).toEntity(requestDTO);

        verify(employeeRepository, times(1)).save(employee);

        verify(employeeMapper, times(1)).toResponseDTO(savedEmployee);
    }


//TEST 3
    @Test
    void findByIdShouldReturnEmployeeWhenExists() {

        // ARRANGE
        Long id = 1L;

        Employee employee = new Employee();
        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeRepository.findById(id))
                .thenReturn(Optional.of(employee));

        when(employeeMapper.toResponseDTO(employee))
                .thenReturn(responseDTO);


        Optional<EmployeeResponseDTO> result =
                employeeService.findById(id);


        assertTrue(result.isPresent());
        assertEquals(responseDTO, result.get());

        verify(employeeRepository, times(1)).findById(id);
    }

//TEST 4
    @Test
    void findByIdShouldReturnEmptyWhenEmployeeDoesNotExist() {

          Long id = 999L;

        when(employeeRepository.findById(id))
                .thenReturn(Optional.empty());


        Optional<EmployeeResponseDTO> result =
                employeeService.findById(id);


        assertTrue(result.isEmpty());

        verify(employeeRepository, times(1)).findById(id);

        verify(employeeMapper, never()).toResponseDTO(any());
    }

    //TEST 5

    @Test
    void updateShouldReturnUpdatedEmployee() {


        Long id = 1L;

        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO();
        requestDTO.setFirstName("Saul");
        requestDTO.setMiddleName("TEST");
        requestDTO.setPaternalLastName("Rojo");
        requestDTO.setMaternalLastName("Garcia");
        requestDTO.setAge(31);
        requestDTO.setGender("M");

        Employee existingEmployee = new Employee();
        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeRepository.findById(id))
                .thenReturn(Optional.of(existingEmployee));

        when(employeeRepository.save(existingEmployee))
                .thenReturn(existingEmployee);

        when(employeeMapper.toResponseDTO(existingEmployee))
                .thenReturn(responseDTO);


        EmployeeResponseDTO result =
                employeeService.update(id, requestDTO);

        // ASSERT
        assertNotNull(result);
        assertEquals("Saul", existingEmployee.getFirstName());
        assertEquals(31, existingEmployee.getAge());

        verify(employeeRepository, times(1)).findById(id);
        verify(employeeRepository, times(1)).save(existingEmployee);
    }


    @Test
    void updateShouldThrowExceptionWhenEmployeeDoesNotExist() {

         Long id = 999L;

        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO();

        when(employeeRepository.findById(id))
                .thenReturn(Optional.empty());


        EmployeeNotFoundException exception = assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.update(id, requestDTO)
        );

        assertEquals(
                "Employee not found with id: 999",
                exception.getMessage()
        );

        verify(employeeRepository, times(1)).findById(id);

        verify(employeeRepository, never()).save(any());
    }

    //TEST 7

    @Test
    void deleteShouldDeleteEmployeeWhenExists() {
        Long id = 1L;
        Employee employee = new Employee();

        when(employeeRepository.findById(id))
                .thenReturn(Optional.of(employee));

        employeeService.delete(id);

        verify(employeeRepository, times(1)).findById(id);
        verify(employeeRepository, times(1)).delete(employee);
    }


    //TEST

    @Test
    void searchByNameShouldReturnEmployeesWhenFound() {

        String name = "Saul";

        Employee employee = new Employee();
        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeRepository.searchByName(name))
                .thenReturn(List.of(employee));

        when(employeeMapper.toResponseDTO(employee))
                .thenReturn(responseDTO);

        List<EmployeeResponseDTO> result =
                employeeService.searchByName(name);

        assertEquals(1, result.size());
        assertEquals(responseDTO, result.get(0));

        verify(employeeRepository, times(1)).searchByName(name);
        verify(employeeMapper, times(1)).toResponseDTO(employee);
    }




    @Test
    void searchByNameShouldReturnEmptyListWhenNotFound() {

        String name = "Saul";

        when(employeeRepository.searchByName(name))
                .thenReturn(List.of());

        List<EmployeeResponseDTO> result =
                employeeService.searchByName(name);

        assertTrue(result.isEmpty());

        verify(employeeRepository, times(1)).searchByName(name);
        verify(employeeMapper, never()).toResponseDTO(any());
    }




    @Test
    void searchByNameShouldReturnEmptyListWhenNameIsBlank() {

        List<EmployeeResponseDTO> result =
                employeeService.searchByName("   ");

        assertTrue(result.isEmpty());

        verify(employeeRepository, never()).searchByName(any());
    }



    @Test
    void saveAllShouldReturnSavedEmployees() {

        EmployeeRequestDTO request1 = new EmployeeRequestDTO();
        request1.setFirstName("Saul");

        EmployeeRequestDTO request2 = new EmployeeRequestDTO();
        request2.setFirstName("Carlos");

        Employee employee1 = new Employee();
        Employee employee2 = new Employee();

        Employee saved1 = new Employee();
        Employee saved2 = new Employee();

        EmployeeResponseDTO response1 = new EmployeeResponseDTO();
        EmployeeResponseDTO response2 = new EmployeeResponseDTO();

        when(employeeMapper.toEntity(request1)).thenReturn(employee1);
        when(employeeMapper.toEntity(request2)).thenReturn(employee2);

        when(employeeRepository.saveAll(List.of(employee1, employee2)))
                .thenReturn(List.of(saved1, saved2));

        when(employeeMapper.toResponseDTO(saved1)).thenReturn(response1);
        when(employeeMapper.toResponseDTO(saved2)).thenReturn(response2);

        List<EmployeeResponseDTO> result =
                employeeService.saveAll(List.of(request1, request2));

        assertEquals(2, result.size());

        verify(employeeRepository, times(1))
                .saveAll(List.of(employee1, employee2));
    }

    // TEST PATCH 1
    @Test
    void patchShouldUpdateOnlyProvidedFields() {

        Long id = 3L;

        Employee existingEmployee = new Employee();
        existingEmployee.setFirstName("Carlos");
        existingEmployee.setPosition("Java Developer");
        existingEmployee.setAge(28);

        EmployeePatchDTO patchDTO = new EmployeePatchDTO();
        patchDTO.setPosition("Java Senior");

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        when(employeeRepository.findById(id))
                .thenReturn(Optional.of(existingEmployee));

        when(employeeRepository.save(existingEmployee))
                .thenReturn(existingEmployee);

        when(employeeMapper.toResponseDTO(existingEmployee))
                .thenReturn(responseDTO);

        EmployeeResponseDTO result = employeeService.patch(id, patchDTO);

        assertNotNull(result);
        assertEquals("Java Senior", existingEmployee.getPosition());
        assertEquals("Carlos", existingEmployee.getFirstName());
        assertEquals(28, existingEmployee.getAge());

        verify(employeeRepository, times(1)).findById(id);
        verify(employeeRepository, times(1)).save(existingEmployee);
        verify(employeeMapper, times(1)).toResponseDTO(existingEmployee);
    }

    // TEST PATCH 2
    @Test
    void patchShouldThrowExceptionWhenEmployeeDoesNotExist() {

        Long id = 999L;

        EmployeePatchDTO patchDTO = new EmployeePatchDTO();
        patchDTO.setPosition("Java Senior");

        when(employeeRepository.findById(id))
                .thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.patch(id, patchDTO)
        );

        assertEquals(
                "Employee not found with id: 999",
                exception.getMessage()
        );

        verify(employeeRepository, times(1)).findById(id);
        verify(employeeRepository, never()).save(any());
        verify(employeeMapper, never()).toResponseDTO(any());
    }
}
