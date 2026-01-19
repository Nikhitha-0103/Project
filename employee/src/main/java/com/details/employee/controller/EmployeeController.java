package com.details.employee.controller;

import com.details.employee.entity.Employee;
import com.details.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")

public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service){
        this.service=service;
    }
    @PostMapping("create")
    public ResponseEntity<Employee>createEmployee(@Validated @RequestBody Employee employee){
        return ResponseEntity.status(201).body(service.createEmployee(employee));
    }
    @GetMapping("getAll")
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }
    @GetMapping("getAll/{id}")
    public ResponseEntity<Employee>getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok(service.getEmployeeById(id));
    }
    @PutMapping("update/{id}")
    public ResponseEntity<Employee>updateEmployee(@PathVariable Long id, @Validated @RequestBody Employee employee){
        return ResponseEntity.ok(service.updateEmployee(id,employee));
    }
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void>deleteEmployee(@PathVariable Long id){
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
    

}
