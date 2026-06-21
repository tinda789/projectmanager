package com.manager.manager.dto;
import lombok.Data;
@Data
public class UserDTO {
    private String id;
    private String username;
    private String password; // Dùng khi tạo mới/đổi mật khẩu
    private String employeeId;
    private String role;
    private String status;
}