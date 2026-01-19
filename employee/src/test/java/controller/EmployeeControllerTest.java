package controller;

import com.details.employee.controller.EmployeeController;
import com.details.employee.entity.Employee;
import com.details.employee.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Employee employee;

    @BeforeEach
    void setup() {
        employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Nikhitha");
        employee.setLastName("Polusani");
        employee.setEmail("nikhitha@capgemini.com");
        employee.setDepartment("CSE");
        employee.setJobTitle("manager");
    employee.setSalary(46000.00);
    }

    @Test
    void testCreateEmployee() throws Exception {
        when(service.createEmployee(any(Employee.class))).thenReturn(employee);

        mockMvc.perform(post("/api/employee/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Nikhitha"));

        verify(service).createEmployee(any(Employee.class));
    }

    @Test
    void testGetAllEmployees() throws Exception {
        when(service.getAllEmployees()).thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employee/getAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Nikhitha"));

        verify(service).getAllEmployees();
    }

    @Test
    void testGetEmployeeById() throws Exception {
        when(service.getEmployeeById(1L)).thenReturn(employee);

        mockMvc.perform(get("/api/employee/getAll/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("nikhitha@capgemini.com"));

        verify(service).getEmployeeById(1L);
    }

    @Test
    void testUpdateEmployee() throws Exception {
        when(service.updateEmployee(eq(1L), any(Employee.class))).thenReturn(employee);

        mockMvc.perform(put("/api/employee/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.jobTitle").value("Java Developer"));

        verify(service).updateEmployee(eq(1L), any(Employee.class));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        doNothing().when(service).deleteEmployee(1L);

        mockMvc.perform(delete("/api/employee/delete/1"))
                .andExpect(status().isNoContent());

        verify(service).deleteEmployee(1L);
    }
}