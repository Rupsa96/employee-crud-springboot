
package com.example.employeecrud.service;

import com.example.employeecrud.model.Employee;
import com.example.employeecrud.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.example.employeecrud.model.UpdateEmployeeRequest;
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // READ - All employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // READ - Employee by Employee ID

    public Optional<Employee> getEmployeeByEmployeeId(int employeeId) {
        return employeeRepository.findByEmployeeId(employeeId);
    }

    // UPDATE


    public Optional<Employee> updateEmployee(
            int employeeId,
            UpdateEmployeeRequest request) {

        Optional<Employee> employeeOptional =
                employeeRepository.findByEmployeeId(employeeId);

        if (employeeOptional.isEmpty()) {
            return Optional.empty();
        }

        Employee existingEmployee = employeeOptional.get();

        existingEmployee.setEmployeeName(request.getEmployeeName());
        existingEmployee.setEmployeeEmail(request.getEmployeeEmail());
        existingEmployee.setLocation(request.getLocation());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return Optional.of(updatedEmployee);
    }

    // DELETE

    public boolean deleteEmployee(int employeeId) {

        Optional<Employee> employee =
                employeeRepository.findByEmployeeId(employeeId);

        if (employee.isPresent()) {
            employeeRepository.delete(employee.get());
            return true;
        }

        return false;
    }
}