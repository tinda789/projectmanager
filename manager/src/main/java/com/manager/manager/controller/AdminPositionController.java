package com.manager.manager.controller;

import com.manager.manager.dto.ApiResponse;
import com.manager.manager.model.Position;
import com.manager.manager.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/positions")
@RequiredArgsConstructor
public class AdminPositionController {
    private final PositionService positionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Position>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách chức vụ thành công!", positionService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Position>> getById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success("Tìm thấy chức vụ!", positionService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Position>> create(@RequestBody Position pos) {
        return ResponseEntity.ok(ApiResponse.success("Tạo chức vụ thành công!", positionService.create(pos)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Position>> update(@PathVariable String id, @RequestBody Position pos) {
        return ResponseEntity.ok(ApiResponse.success("Cập nhật chức vụ thành công!", positionService.update(id, pos)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        positionService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Xóa chức vụ thành công!", null));
    }
}