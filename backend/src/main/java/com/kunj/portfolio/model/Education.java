package com.kunj.portfolio.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Education {
    private String school;
    private String degree;
    private String location;
    private String year;
    private String gpa;
    private List<Project> projects;
}

