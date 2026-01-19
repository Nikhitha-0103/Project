package service;

import com.details.employee.entity.Employee;
import com.details.employee.repository.EmployeeRepository;
import com.details.employee.service.EmployeeServiceImp;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeServiceImp service;

    private Employee employee;

    @BeforeEach
    void setup() {
        employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Nikhitha");
        employee.setLastName("Polusani");
        employee.setEmail("nikhitha@capgemini.com");
        employee.setDepartment("CSE");
        employee.setJobTitle("Java Developer");
        employee.setSalary(46000.00);
    }

    @Test
    void testCreateEmployee() {
        when(repository.save(employee)).thenReturn(employee);
        Employee result = service.createEmployee(employee);
        assertEquals(employee, result);
        verify(repository).save(employee);
    }

    @Test
    void testGetAllEmployees() {
        when(repository.findAll()).thenReturn(List.of(employee));
        List<Employee> result = service.getAllEmployees();
        assertEquals(1, result.size());
        assertEquals("Nikhitha", result.get(0).getFirstName());
        verify(repository).findAll();
    }

    @Test
    void testGetEmployeeById() {
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        Employee result = service.getEmployeeById(1L);
        assertEquals("Nikhitha", result.getFirstName());
        verify(repository).findById(1L);
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> {
            service.getEmployeeById(99L);
        });
        verify(repository).findById(99L);
    }

    @Test
    void testUpdateEmployee() {
        Employee updatedDetails = new Employee();
        updatedDetails.setFirstName("Updated");
        updatedDetails.setLastName("Name");
        updatedDetails.setEmail("updated@email.com");
        updatedDetails.setDepartment("IT");
        updatedDetails.setJobTitle("Senior Developer");
        updatedDetails.setSalary(30000.00);

        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        when(repository.save(any(Employee.class))).thenReturn(updatedDetails);

        Employee result = service.updateEmployee(1L, updatedDetails);
        assertEquals("Updated", result.getFirstName());
        verify(repository).save(any(Employee.class));
    }

    @Test
    void testDeleteEmployee() {
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        doNothing().when(repository).delete(employee);
        service.deleteEmployee(1L);
        verify(repository).delete(employee);
    }
}