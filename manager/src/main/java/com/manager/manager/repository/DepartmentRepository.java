package com.manager.manager.repository;
import com.manager.manager.model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DepartmentRepository extends MongoRepository<Department, String> {
    boolean existsByDepartmentCode(String departmentCode);
}