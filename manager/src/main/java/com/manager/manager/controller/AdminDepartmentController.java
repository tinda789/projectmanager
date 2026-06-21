package com.manager.manager.controller;

import com.manager.manager.dto.ApiResponse;
import com.manager.manager.model.Department;
import com.manager.manager.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/departments")
@RequiredArgsConstructor
public class AdminDepartmentController {
    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Department>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách phòng ban thành công!", departmentService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> getById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success("Tìm thấy phòng ban!", departmentService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> create(@RequestBody Department dept) {
        return ResponseEntity.ok(ApiResponse.success("Tạo phòng ban thành công!", departmentService.create(dept)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> update(@PathVariable String id, @RequestBody Department dept) {
        return ResponseEntity.ok(ApiResponse.success("Cập nhật phòng ban thành công!", departmentService.update(id, dept)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        departmentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Xóa phòng ban thành công!", null));
    }
}