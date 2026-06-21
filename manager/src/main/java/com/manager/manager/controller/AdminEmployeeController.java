package com.manager.manager.controller;

import com.manager.manager.dto.ApiResponse;
import com.manager.manager.dto.EmployeeDTO;
import com.manager.manager.model.Employee;
import com.manager.manager.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/employees")
@RequiredArgsConstructor
public class AdminEmployeeController {
    
    private final EmployeeService employeeService;

    // 1. LẤY DANH SÁCH TẤT CẢ NHÂN VIÊN
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách nhân viên thành công!", employeeService.getAll()));
    }

    // 2. TẠO MỚI HỒ SƠ NHÂN VIÊN
    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> create(@RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(ApiResponse.success("Tạo hồ sơ nhân viên thành công!", employeeService.create(dto)));
    }

    // 3. THAY ĐỔI / CẬP NHẬT THÔNG TIN NHÂN VIÊN THEO ID
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> update(@PathVariable String id, @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(ApiResponse.success("Cập nhật thông tin nhân viên thành công!", employeeService.update(id, dto)));
    }

    // 4. XÓA BỎ HỒ SƠ NHÂN VIÊN THEO ID (Chức năng mới bổ sung)
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        employeeService.delete(id); // Gọi xuống tầng service xử lý xóa dữ liệu ngầm
        return ResponseEntity.ok(ApiResponse.success("Xóa hồ sơ nhân viên thành công!", null));
    }
}