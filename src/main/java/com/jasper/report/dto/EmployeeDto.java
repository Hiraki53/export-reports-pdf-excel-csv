package com.jasper.report.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

	    private String employeeId;
	    private String employeeName;
	    private String department;
	    private String position;
	    private Integer assembleLevel;
	    private Integer cobolLevel;
	    private Integer javaLevel;
	    private Integer pythonLevel;
	    private Integer experienceYrs;
}
