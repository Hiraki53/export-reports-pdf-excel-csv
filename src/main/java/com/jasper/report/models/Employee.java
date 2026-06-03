package com.jasper.report.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    private Long id;

    private String employeeId;
    private String employeeName;
    private String department;
    private String position;
    private String project;
    private Integer assembleLevel;
    private Integer cobolLevel;
    private Integer javaLevel;
    private Integer pythonLevel;
    private Integer experienceYrs;

    // getters/setters
}