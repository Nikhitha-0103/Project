package com.details.employee.service;

import com.details.employee.entity.Employee;

import com.details.employee.repository.EmployeeRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeServiceImp implements EmployeeService{
    private final EmployeeRepository repository;
    public EmployeeServiceImp(EmployeeRepository repository){
        this.repository=repository;
    }
    @Override
    public Employee createEmployee(Employee employee){
        return repository.save(employee);
    }
    @Override
    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }
    @Override
    public Employee getEmployeeById(Long Id){
        return repository.findById(Id).orElseThrow(()->new EntityNotFoundException("Employee not found with id"+Id));

    }
    @Override
    public Employee updateEmployee(Long id, Employee employeeDetails){
        Employee employee=getEmployeeById(id);
        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setJobTitle(employeeDetails.getJobTitle());
        employee.setSalary(employeeDetails.getSalary());
        return repository.save(employee);
    }
    @Override

    public void deleteEmployee(Long id){
        Employee employee=getEmployeeById(id);
        repository.delete(employee);
    }

}
