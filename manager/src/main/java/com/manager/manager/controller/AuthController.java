package com.manager.manager.controller;

import com.manager.manager.dto.ApiResponse;
import com.manager.manager.dto.AuthResponse;
import com.manager.manager.dto.LoginRequest;
import com.manager.manager.model.User;
import com.manager.manager.model.Role;
import com.manager.manager.repository.UserRepository;
import com.manager.manager.repository.RoleRepository;
import com.manager.manager.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository; // 🌟 THÊM MỚI: Inject để tìm tên quyền từ ID
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        // 1. Thực hiện xác thực tài khoản và mật khẩu qua Spring Security
        org.springframework.security.core.Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 2. Tìm thông tin User trong MongoDB
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        
        // 3. Sinh chuỗi mã hóa Token JWT bảo mật
        String token = jwtTokenProvider.generateToken(authentication);

        Role role = roleRepository.findById(user.getRoleId()).orElse(null);
        String roleName = role != null ? role.getName() : "ROLE_EMPLOYEE";

        // 5. Trả phản hồi chứa Token và tên Quyền về cho Frontend Next.js
        AuthResponse authResponse = new AuthResponse(token, user.getUsername(), roleName);
        return ResponseEntity.ok(ApiResponse.success("Đăng nhập hệ thống thành công!", authResponse));
    }
}
