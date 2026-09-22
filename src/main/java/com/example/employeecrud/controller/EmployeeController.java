package com.example.employeecrud.controller;

import com.example.employeecrud.model.Employee;
import com.example.employeecrud.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.employeecrud.model.UpdateEmployeeRequest;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    // READ - All employees
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // READ - By MongoDB ID

    @GetMapping("/display/{employeeId}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable int employeeId) {

        return employeeService
                .getEmployeeByEmployeeId(employeeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE


    @PutMapping("/update/{employeeId}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable int employeeId,
            @RequestBody UpdateEmployeeRequest request) {

        Optional<Employee> updatedEmployee =
                employeeService.updateEmployee(employeeId, request);

        if (updatedEmployee.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedEmployee.get());
    }

    // DELETE

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable int employeeId) {

        boolean deleted =
                employeeService.deleteEmployee(employeeId);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}