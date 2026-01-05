package com.example.model;

import lombok.Data;

@Data
public class Employee {

    private int id;
    private String name;
    private Skill skill;

    private int regularHours;
    private int overtimeHours;

    private boolean available = true;
}
