package com.manager.manager.controller;

import com.manager.manager.dto.ApiResponse;
import com.manager.manager.dto.UserDTO;
import com.manager.manager.model.User;
import com.manager.manager.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {
    
    private final UserService userService;

    // 1. LẤY DANH SÁCH TẤT CẢ TÀI KHOẢN
    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách tài khoản thành công!", userService.getAllUsers()));
    }

    // 2. CẤP TÀI KHOẢN MỚI
    @PostMapping
    public ResponseEntity<ApiResponse<User>> create(@RequestBody UserDTO dto) {
        return ResponseEntity.ok(ApiResponse.success("Tạo tài khoản thành công!", userService.createUser(dto)));
    }

    // 3. CẬP NHẬT QUYỀN HẠN / TRẠNG THÁI TÀI KHOẢN (Chức năng mới bổ sung)
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> update(@PathVariable String id, @RequestBody UserDTO dto) {
        return ResponseEntity.ok(ApiResponse.success("Cập nhật thông tin tài khoản thành công!", userService.updateUser(id, dto)));
    }

    // 4. XÓA BỎ TÀI KHOẢN
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("Xóa tài khoản thành công!", null));
    }
}
