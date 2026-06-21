package com.manager.manager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "positions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    @Id
    private String id;

    @Indexed(unique = true)
    private String positionCode; // Ví dụ: CV_DIR, CV_STAFF

    private String positionName;
    private Double baseSalaryCoefficient; 
}