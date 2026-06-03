package com.jasper.report.controllers;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jasper.report.dto.ResourceSkillExportDto;
import com.jasper.report.enums.ExportColumn;
import com.jasper.report.services.ExcelExportService;

@RestController
@RequestMapping("/excel")
public class ExcelController {

    @Autowired
    private ExcelExportService service;

    @PostMapping("/export")
    public ResponseEntity<InputStreamResource> exportExcel(
            @RequestBody ResourceSkillExportDto  request)
            throws Exception {

        Set<ExportColumn> selectedColumns =
                new HashSet<>(request.getColumns());

        InputStreamResource file =
                new InputStreamResource(
                        service.exportExcel(selectedColumns));

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=skills.xlsx")
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(file);
    }
}