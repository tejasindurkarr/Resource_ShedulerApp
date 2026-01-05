package com.example.controller;

import com.example.data.DataLoader;
import com.example.model.Employee;
import com.example.model.Project;
import com.example.service.AnalysisService;
import com.example.service.SchedulerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class SchedulingMvcController {

    private final SchedulerService schedulerService;
    private final AnalysisService analysisService;
    private final DataLoader dataLoader;

    @GetMapping("/")
    public String showDashboard(Model model) {

        List<Employee> employees = dataLoader.loadEmployees();
        List<Project> projects = dataLoader.loadProjects();

        schedulerService.schedule(projects, employees);

        double utilization = analysisService.overallUtilization(employees);

        model.addAttribute("employees", employees);
        model.addAttribute("projects", projects);
        model.addAttribute("utilization", utilization);

        return "dashboard"; // thymeleaf page name
    }
}
