package com.kunj.portfolio.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Job {
    private String company;
    private String location;
    private String role;
    private String period;
    private List<String> highlights;
}
