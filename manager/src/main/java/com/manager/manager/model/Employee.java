package com.manager.manager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    private String id;

    @Indexed(unique = true)
    private String employeeCode; // Ví dụ: NV001, NV002

    private String fullName;
    private String phone;
    private String emailPersonal; // Email cá nhân của nhân viên
    private Date dateOfBirth;

    private String departmentId; // Liên kết tới bảng Department
    private String positionId;   // Liên kết tới bảng Position
}