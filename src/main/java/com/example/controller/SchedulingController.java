package com.example.controller;

import com.example.data.DataLoader;

import com.example.model.*;
import com.example.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SchedulingController {

    private final SchedulerService schedulerService;
    private final AnalysisService analysisService;
    private final DataLoader dataLoader;

    @GetMapping("/schedule")
    public String runScheduling() {

        List<Employee> employees = dataLoader.loadEmployees();
        List<Project> projects = dataLoader.loadProjects();

        schedulerService.schedule(projects, employees);

        double utilization = analysisService.overallUtilization(employees);

        return "Scheduling completed. Overall utilization = " + utilization;
    }
}
