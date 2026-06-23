package com.jasper.report.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {
    
    @GetMapping("/export-page")
    public String exportPage() {
        return "export-test";
    }
    
}
