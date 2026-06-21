package com.manager.manager.repository;
import com.manager.manager.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
    boolean existsByEmployeeCode(String employeeCode);
}