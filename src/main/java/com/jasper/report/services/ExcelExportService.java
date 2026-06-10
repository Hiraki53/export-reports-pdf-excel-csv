package com.jasper.report.services;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.jasper.report.Mapper.EmployeeMapper;
import com.jasper.report.dto.EmployeeDto;
import com.jasper.report.enums.ExportColumn;
import com.jasper.report.models.Employee;
import com.jasper.report.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExcelExportService {
	
	private final EmployeeRepository employeeRepository;

	private final EmployeeMapper empMapper;
	
    // Insert Row Index
    private static final int DATA_START_ROW = 9;
	
	public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(empMapper::toResponse)
                .toList();
    }
	
	// Map the Columns
	private static final Map<ExportColumn, Integer> COLUMN_MAPPING =
	        Map.of(
	                ExportColumn.EMPLOYEE_ID, 2,
	                ExportColumn.EMPLOYEE_NAME, 3,
	                ExportColumn.DEPARTMENT, 4,
	                ExportColumn.POSITION, 5,
	                ExportColumn.ASSEMBLE_LEVEL, 23,
	                ExportColumn.COBOL_LEVEL, 25,
	                ExportColumn.JAVA_LEVEL, 29,
	                ExportColumn.PYTHON_LEVEL, 31
	        );

	public ByteArrayInputStream exportExcel(
	        Set<ExportColumn> selectedColumns) throws Exception {

        ClassPathResource resource =
                new ClassPathResource(
                        "report-templates/skill-matrix-template.xlsx");

        Workbook workbook =
                WorkbookFactory.create(resource.getInputStream());

        Sheet sheet = workbook.getSheetAt(0);
        
        // Hide Selected Columns
        for (Map.Entry<ExportColumn, Integer> entry
                : COLUMN_MAPPING.entrySet()) {

            if (!selectedColumns.contains(entry.getKey())) {

                sheet.setColumnHidden(
                        entry.getValue(),
                        true
                );
            }
        }
        
        List<EmployeeDto> employees = getAllEmployees();

        int startRow = DATA_START_ROW;
        
        for(EmployeeDto emp : employees) {

            Row row = sheet.getRow(startRow);

            if(row == null) {
                row = sheet.createRow(startRow);
            }

            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.EMPLOYEE_ID), emp.getEmployeeId());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.EMPLOYEE_NAME), emp.getEmployeeName());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.DEPARTMENT), emp.getDepartment());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.POSITION), emp.getPosition());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.ASSEMBLE_LEVEL), emp.getAssembleLevel());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.COBOL_LEVEL), emp.getCobolLevel());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.JAVA_LEVEL), emp.getJavaLevel());
            setCellValue(row, COLUMN_MAPPING.get(ExportColumn.PYTHON_LEVEL), emp.getPythonLevel());

            startRow++;
        }
        
        
        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        workbook.write(out);
        workbook.close();
        
        return new ByteArrayInputStream(
                out.toByteArray());
    }
    
    // Helper (String)
    private void setCellValue(Row row, int columnIndex, String value) {

        Cell cell = row.getCell(columnIndex);

        if (cell == null) {
            cell = row.createCell(columnIndex);
        }

        cell.setCellValue(value);
    }
    
    // Helper (Integer)
    private void setCellValue(Row row, int columnIndex, Integer value) {

        Cell cell = row.getCell(columnIndex);

        if (cell == null) {
            cell = row.createCell(columnIndex);
        }

        if (value != null) {
            cell.setCellValue(value);
        }
    }
	
    public List<EmployeeDto> getTestData(){
    	
    	return List.of(
    
    	    EmployeeDto.builder()
    	            .employeeId("EMP-001")
    	            .employeeName("Alice Smith")
    	            .department("Engineering")
    	            .position("Java Developer")
    	            .javaLevel(3)
    	            .assembleLevel(1)
    	            .cobolLevel(0)
    	            .pythonLevel(2)
    	            .experienceYrs(3)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-002")
    	            .employeeName("Bob Jones")
    	            .department("Engineering")
    	            .position("Senior Python Developer")
    	            .javaLevel(2)
    	            .assembleLevel(0)
    	            .cobolLevel(0)
    	            .pythonLevel(5)
    	            .experienceYrs(8)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-003")
    	            .employeeName("Charlie Brown")
    	            .department("Legacy Systems")
    	            .position("Mainframe Specialist")
    	            .javaLevel(1)
    	            .assembleLevel(5)
    	            .cobolLevel(5)
    	            .pythonLevel(1)
    	            .experienceYrs(15)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-004")
    	            .employeeName("Diana Prince")
    	            .department("Engineering")
    	            .position("Senior Java Developer")
    	            .javaLevel(5)
    	            .assembleLevel(4)
    	            .cobolLevel(4)
    	            .pythonLevel(2)
    	            .experienceYrs(7)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-005")
    	            .employeeName("Evan Wright")
    	            .department("Data Science")
    	            .position("Data Engineer")
    	            .javaLevel(3)
    	            .assembleLevel(0)
    	            .cobolLevel(0)
    	            .pythonLevel(4)
    	            .experienceYrs(4)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-006")
    	            .employeeName("Fiona Gallagher")
    	            .department("Engineering")
    	            .position("Junior Developer")
    	            .javaLevel(2)
    	            .assembleLevel(1)
    	            .cobolLevel(0)
    	            .pythonLevel(2)
    	            .experienceYrs(1)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-007")
    	            .employeeName("George Clark")
    	            .department("Infrastructure")
    	            .position("DevOps Engineer")
    	            .javaLevel(3)
    	            .assembleLevel(2)
    	            .cobolLevel(1)
    	            .pythonLevel(4)
    	            .experienceYrs(6)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-008")
    	            .employeeName("Hannah Abbott")
    	            .department("Legacy Systems")
    	            .position("COBOL Programmer")
    	            .javaLevel(1)
    	            .assembleLevel(3)
    	            .cobolLevel(4)
    	            .pythonLevel(0)
    	            .experienceYrs(10)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-009")
    	            .employeeName("Ian Malcolm")
    	            .department("Research")
    	            .position("Data Scientist")
    	            .javaLevel(2)
    	            .assembleLevel(0)
    	            .cobolLevel(0)
    	            .pythonLevel(5)
    	            .experienceYrs(12)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-010")
    	            .employeeName("Julia Roberts")
    	            .department("Engineering")
    	            .position("Tech Lead")
    	            .javaLevel(5)
    	            .assembleLevel(2)
    	            .cobolLevel(2)
    	            .pythonLevel(3)
    	            .experienceYrs(11)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-011")
    	            .employeeName("Kevin Mitnick")
    	            .department("Security")
    	            .position("Security Engineer")
    	            .javaLevel(4)
    	            .assembleLevel(4)
    	            .cobolLevel(1)
    	            .pythonLevel(4)
    	            .experienceYrs(9)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-012")
    	            .employeeName("Laura Croft")
    	            .department("Engineering")
    	            .position("Automation Engineer")
    	            .javaLevel(3)
    	            .assembleLevel(1)
    	            .cobolLevel(0)
    	            .pythonLevel(4)
    	            .experienceYrs(5)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-013")
    	            .employeeName("Michael Scott")
    	            .department("Management")
    	            .position("Engineering Manager")
    	            .javaLevel(2)
    	            .assembleLevel(1)
    	            .cobolLevel(1)
    	            .pythonLevel(2)
    	            .experienceYrs(14)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-014")
    	            .employeeName("Nina Simone")
    	            .department("Engineering")
    	            .position("Backend Developer")
    	            .javaLevel(4)
    	            .assembleLevel(2)
    	            .cobolLevel(0)
    	            .pythonLevel(3)
    	            .experienceYrs(4)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-015")
    	            .employeeName("Oscar Martinez")
    	            .department("Finance Tech")
    	            .position("Systems Analyst")
    	            .javaLevel(2)
    	            .assembleLevel(3)
    	            .cobolLevel(4)
    	            .pythonLevel(2)
    	            .experienceYrs(8)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-016")
    	            .employeeName("Peggy Carter")
    	            .department("Engineering")
    	            .position("QA Engineer")
    	            .javaLevel(3)
    	            .assembleLevel(0)
    	            .cobolLevel(0)
    	            .pythonLevel(3)
    	            .experienceYrs(3)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-017")
    	            .employeeName("Quentin Tarantino")
    	            .department("Research")
    	            .position("AI Researcher")
    	            .javaLevel(1)
    	            .assembleLevel(1)
    	            .cobolLevel(0)
    	            .pythonLevel(5)
    	            .experienceYrs(6)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-018")
    	            .employeeName("Rachel Green")
    	            .department("Engineering")
    	            .position("Intern")
    	            .javaLevel(1)
    	            .assembleLevel(0)
    	            .cobolLevel(0)
    	            .pythonLevel(1)
    	            .experienceYrs(0)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-019")
    	            .employeeName("Steve Rogers")
    	            .department("Legacy Systems")
    	            .position("Senior Assembler Programmer")
    	            .javaLevel(2)
    	            .assembleLevel(5)
    	            .cobolLevel(3)
    	            .pythonLevel(1)
    	            .experienceYrs(20)
    	            .build(),

    	    EmployeeDto.builder()
    	            .employeeId("EMP-020")
    	            .employeeName("Tony Stark")
    	            .department("Engineering")
    	            .position("Principal Architect")
    	            .javaLevel(5)
    	            .assembleLevel(5)
    	            .cobolLevel(2)
    	            .pythonLevel(5)
    	            .experienceYrs(16)
    	            .build()
    	);
    	
    }

}
