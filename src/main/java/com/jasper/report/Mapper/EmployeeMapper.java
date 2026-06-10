package com.jasper.report.Mapper;

import org.springframework.stereotype.Component;

import com.jasper.report.dto.EmployeeDto;
import com.jasper.report.models.Employee;

@Component
public class EmployeeMapper {
	
	public EmployeeDto toResponse(Employee employee) {
		
		if(employee == null) return null;
		EmployeeDto dto = new EmployeeDto();
		dto.setEmployeeId(employee.getEmployeeId());
		dto.setEmployeeName(employee.getEmployeeName());
		dto.setDepartment(employee.getDepartment());
		dto.setPosition(employee.getPosition());
		dto.setAssembleLevel(employee.getAssembleLevel());
		dto.setCobolLevel(employee.getCobolLevel());
		dto.setJavaLevel(employee.getJavaLevel());
		dto.setPythonLevel(employee.getPythonLevel());
		dto.setExperienceYrs(employee.getExperienceYrs());
		
		return dto;
	}

}
