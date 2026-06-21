package com.manager.manager.service;

import com.manager.manager.dto.EmployeeDTO;
import com.manager.manager.exception.BadRequestException;
import com.manager.manager.exception.ResourceNotFoundException;
import com.manager.manager.model.Employee;
import com.manager.manager.repository.DepartmentRepository;
import com.manager.manager.repository.EmployeeRepository;
import com.manager.manager.repository.PositionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;

    public List<Employee> getAll() { return employeeRepository.findAll(); }

    public Employee create(EmployeeDTO dto) {
        if (employeeRepository.existsByEmployeeCode(dto.getEmployeeCode())) {
            throw new BadRequestException("Mã nhân viên đã tồn tại!");
        }
        validateRelations(dto.getDepartmentId(), dto.getPositionId());
        
        Employee emp = new Employee();
        return updateEmployeeFields(emp, dto);
    }

    public Employee update(String id, EmployeeDTO dto) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhân viên!"));
        validateRelations(dto.getDepartmentId(), dto.getPositionId());
        
        return updateEmployeeFields(emp, dto);
    }

    private void validateRelations(String deptId, String posId) {
        if (!departmentRepository.existsById(deptId)) throw new ResourceNotFoundException("Không tìm thấy phòng ban!");
        if (!positionRepository.existsById(posId)) throw new ResourceNotFoundException("Không tìm thấy chức vụ!");
    }

    private Employee updateEmployeeFields(Employee emp, EmployeeDTO dto) {
        emp.setEmployeeCode(dto.getEmployeeCode());
        emp.setFullName(dto.getFullName());
        emp.setPhone(dto.getPhone());
        emp.setEmailPersonal(dto.getEmailPersonal());
        emp.setDateOfBirth(dto.getDateOfBirth());
        emp.setDepartmentId(dto.getDepartmentId());
        emp.setPositionId(dto.getPositionId());
        return employeeRepository.save(emp);
    }
    public void delete(String id) {
        // 1. Kiểm tra xem nhân viên có tồn tại trong MongoDB không
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy hồ sơ nhân viên để xóa!");
        }
        // 2. Thực hiện xóa bản ghi khỏi database
        employeeRepository.deleteById(id);
    }
}