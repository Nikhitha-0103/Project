package com.details.employee.service;

import com.details.employee.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);
    List<Employee>getAllEmployees();
    Employee getEmployeeById(Long Id);
    Employee updateEmployee(Long id, Employee employeeDetails);
    void deleteEmployee(Long id);

}
