package com.example.model;

import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class Project {

    private int id;
    private LocalDate date;

    private int startHour;
    private int endHour;

    private List<Skill> requiredSkills = new ArrayList<>();
    private List<Employee> assignedEmployees = new ArrayList<>();
}
