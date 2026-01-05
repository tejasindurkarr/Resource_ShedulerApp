package com.example.data;

import com.example.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader {

    public List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            Employee e = new Employee();
            e.setId(i);
            e.setName("Employee-" + i);
            e.setSkill(Skill.values()[i % 5]);
            employees.add(e);
        }
        return employees;
    }

    public List<Project> loadProjects() {
        List<Project> projects = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            Project p = new Project();
            p.setId(i);
            p.setDate(LocalDate.now());
            p.setStartHour(10);
            p.setEndHour(14);
            p.setRequiredSkills(List.of(Skill.values()));
            projects.add(p);
        }
        return projects;
    }
}
