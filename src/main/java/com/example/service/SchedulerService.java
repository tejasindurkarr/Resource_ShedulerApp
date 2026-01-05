package com.example.service;

import com.example.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchedulerService {

    public void schedule(List<Project> projects, List<Employee> employees) {

        for (Project project : projects) {

            for (Skill skill : project.getRequiredSkills()) {

                for (Employee emp : employees) {

                    if (emp.getSkill() == skill && emp.isAvailable()) {

                        project.getAssignedEmployees().add(emp);
                        assignHours(emp, project);
                        emp.setAvailable(false);
                        break;
                    }
                }
            }
        }
    }

    private void assignHours(Employee emp, Project project) {
        int hours = project.getEndHour() - project.getStartHour();

        if (emp.getRegularHours() + hours <= 8) {
            emp.setRegularHours(emp.getRegularHours() + hours);
        } else {
            int overtime = (emp.getRegularHours() + hours) - 8;
            emp.setRegularHours(8);
            emp.setOvertimeHours(emp.getOvertimeHours() + overtime);
        }
    }
}
