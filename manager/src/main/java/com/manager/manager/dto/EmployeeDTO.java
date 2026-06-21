package com.manager.manager.dto;
import lombok.Data;
import java.util.Date;
@Data
public class EmployeeDTO {
    private String id;
    private String employeeCode;
    private String fullName;
    private String phone;
    private String emailPersonal;
    private Date dateOfBirth;
    private String departmentId;
    private String positionId;
}