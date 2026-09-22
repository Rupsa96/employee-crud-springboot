
package com.example.employeecrud.repository;

import com.example.employeecrud.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface EmployeeRepository
        extends MongoRepository<Employee, String> {

    Optional<Employee> findByEmployeeId(int employeeId);
}