package com.manager.manager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;

    @Indexed(unique = true)
    private String username; // Tên đăng nhập (hoặc dùng Email công vụ: admin, nv001)

    private String password; // Mật khẩu (sẽ được mã hóa Bcrypt)

    /**
     * sparse = true cực kỳ quan trọng:
     * Giúp hệ thống bỏ qua kiểm tra trùng lặp nếu trường này bằng null.
     * Tài khoản Admin hệ thống sẽ để trống trường này thoải mái.
     */
    @Indexed(unique = true, sparse = true)
    private String employeeId; 

    private String roleId; // Phân quyền: "ROLE_ADMIN" hoặc "ROLE_EMPLOYEE"

    private String statusId; // Trạng thái: "ACTIVE", "LOCKED"
}