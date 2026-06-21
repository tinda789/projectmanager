package com.manager.manager.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "roles")
@Data
public class Role {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name;        // Ví dụ: ROLE_ADMIN, ROLE_EMPLOYEE
    private String description; // Mô tả: Quản trị viên, Nhân viên thường
}