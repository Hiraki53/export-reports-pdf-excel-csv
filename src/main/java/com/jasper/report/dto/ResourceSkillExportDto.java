package com.jasper.report.dto;

import java.util.List;

import com.jasper.report.enums.ExportColumn;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResourceSkillExportDto  {

    private List<ExportColumn> columns;
}