package com.example.service;

import com.example.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalysisService {

    public double employeeUtilization(Employee emp) {
        return (emp.getRegularHours() + emp.getOvertimeHours()) / 8.0;
    }

    public double overallUtilization(List<Employee> employees) {
        int totalHours = employees.stream()
                .mapToInt(e -> e.getRegularHours() + e.getOvertimeHours())
                .sum();

        return totalHours / (employees.size() * 8.0);
    }
}
