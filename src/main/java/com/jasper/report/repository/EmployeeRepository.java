package com.jasper.report.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jasper.report.models.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	
}