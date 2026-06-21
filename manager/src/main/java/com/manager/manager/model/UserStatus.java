package com.manager.manager.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user_statuses")
@Data
public class UserStatus {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String code;        // Ví dụ: ACTIVE, LOCKED, SUSPENDED
    private String displayName; // Hiển thị: Đang hoạt động, Đã khóa
}
