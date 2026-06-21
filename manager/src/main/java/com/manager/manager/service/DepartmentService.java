package com.manager.manager.service;

import com.manager.manager.exception.BadRequestException;
import com.manager.manager.exception.ResourceNotFoundException;
import com.manager.manager.model.Department;
import com.manager.manager.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    public Department getById(String id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phòng ban với ID: " + id));
    }

    public Department create(Department dept) {
        if (departmentRepository.existsByDepartmentCode(dept.getDepartmentCode())) {
            throw new BadRequestException("Mã phòng ban '" + dept.getDepartmentCode() + "' đã tồn tại!");
        }
        return departmentRepository.save(dept);
    }

    public Department update(String id, Department deptDetails) {
        Department dept = getById(id);
        // Nếu thay đổi mã phòng ban, phải kiểm tra xem mã mới có bị trùng với phòng ban khác không
        if (!dept.getDepartmentCode().equals(deptDetails.getDepartmentCode()) 
                && departmentRepository.existsByDepartmentCode(deptDetails.getDepartmentCode())) {
            throw new BadRequestException("Mã phòng ban mới '" + deptDetails.getDepartmentCode() + "' đã tồn tại!");
        }
        dept.setDepartmentCode(deptDetails.getDepartmentCode());
        dept.setDepartmentName(deptDetails.getDepartmentName());
        dept.setDescription(deptDetails.getDescription());
        return departmentRepository.save(dept);
    }

    public void delete(String id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy phòng ban cần xóa!");
        }
        // Lưu ý bổ sung: Trong thực tế, bạn nên check thêm xem phòng ban này có nhân viên nào đang thuộc về không trước khi xóa
        departmentRepository.deleteById(id);
    }
}