package com.kunj.portfolio.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Portfolio {
    private Profile profile;
    private List<Job> experience;
    private List<Education> education;
    private List<SkillCategory> skills;
}

