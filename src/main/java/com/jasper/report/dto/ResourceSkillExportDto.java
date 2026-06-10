package com.jasper.report.dto;

import java.util.Set;

import com.jasper.report.enums.ExportColumn;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResourceSkillExportDto  {

    private Set<ExportColumn> columns;
}