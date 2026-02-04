package com.kunj.portfolio.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profile {
    private String name;
    private String title; // Full Stack Developer
    private String location;
    private String email;
    private String phone;
    private String linkedin;
    private String gitHub;
    private String summary;
}
