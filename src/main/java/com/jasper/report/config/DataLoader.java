package com.jasper.report.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.jasper.report.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final EmployeeRepository repo;

    @Bean
    CommandLineRunner init() {
        return args -> {
            
        };
    }
}