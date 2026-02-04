package com.kunj.portfolio.service;

import com.kunj.portfolio.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    public Portfolio getPortfolio() {

        Profile profile = new Profile(
                "Kunj Desai",
                "Software Engineer | Full Stack Developer & Distributed Systems ",
                "Jersey City, NJ",
                "kunjdesai303@gmail.com",
                "732.810.5938",
                "https://www.linkedin.com/in/kunj-desai-0805b3179/",
                "https://github.com/KunjDesai96",
                "Software Engineer with over 5 years of professional experience specializing in backend " +
                        "architecture, distributed systems, and financial technology. Extensive experience designing " +
                        "and developing scalable Java/Spring Boot microservices, modernizing legacy systems, and " +
                        "building data pipelines using Snowflake and AWS. Proven ability to lead Agile teams, " +
                        "improve production stability, and deliver high-impact enterprise solutions in fast-paced environments."
        );

        List<Job> experience = List.of(

                new Job(
                        "Goldman Sachs",
                        "New York, NY",
                        "Software Associate",
                        "Dec 2023 – Present",
                        List.of(
                                "Designed and developed high-availability backend services using Java and Spring Boot for internal financial platforms",
                                "Architected large-scale data pipelines integrating Data Lake and Snowflake to support real-time analytics and reporting",
                                "Re-architected legacy backend modules to improve maintainability, scalability, and system reliability",
                                "Implemented robust Java refiners and data controls to ensure compliance and data integrity for GBM Public teams",
                                "Led end-to-end onboarding of new business lines, managing feature development and authentication alignment",
                                "Built automated UI testing frameworks using Selenium and GS AI tools, reducing manual regression testing by ~40%"
                        )
                ),

                new Job(
                        "Goldman Sachs",
                        "New York, NY",
                        "Software Analyst",
                        "Nov 2022 – Dec 2023",
                        List.of(
                                "Enhanced backend enterprise services through performance tuning and targeted refactoring",
                                "Modernized authentication and authorization workflows to align with updated internal security architecture",
                                "Provided production support and incident resolution for mission-critical financial systems",
                                "Collaborated with cross-functional teams to deliver secure, scalable backend features"
                        )
                ),

                new Job(
                        "Apple Inc. (via Tata Consultancy Services)",
                        "Austin, TX",
                        "Software Developer",
                        "Jan 2021 – Nov 2022",
                        List.of(
                                "Developed macOS simulator tools using Swift, enabling developers to run and manage multiple simulators efficiently",
                                "Implemented comprehensive unit test suites to validate macOS application functionality and stability",
                                "Built full-stack banking tools using Java Spring MVC, Hibernate, SQL, and Microservices architecture",
                                "Containerized application environments using Docker to ensure consistent deployment across environments",
                                "Served as Scrum Master, leading sprint planning, standups, and retrospectives for cross-functional teams"
                        )
                ),

                new Job(
                        "Tata Consultancy Services (TCS)",
                        "Edison, NJ",
                        "Software Engineer",
                        "Oct 2020 – Dec 2020",
                        List.of(
                                "Developed internal backend tools using Java and SQL for enterprise financial systems",
                                "Applied AWS cloud services to improve deployment workflows and resource utilization",
                                "Supported full-stack development initiatives across multiple internal projects"
                        )
                ),

                new Job(
                        "Stevens Institute of Technology",
                        "Hoboken, NJ",
                        "Course Assistant – Data Structures",
                        "Sep 2019 – Dec 2019",
                        List.of(
                                "Prepared teaching materials, assignments, and examinations for Data Structures courses",
                                "Assisted students with disabilities by adapting explanations and examples to simplify complex CS concepts",
                                "Provided one-on-one academic support and grading assistance"
                        )
                ),

                new Job(
                        "CIVICA Resource Pvt. Ltd.",
                        "UK / India",
                        "Junior Software Developer",
                        "Feb 2018 – Dec 2018",
                        List.of(
                                "Developed C# and Java MVC backend modules for live systems serving 170+ local government authorities",
                                "Automated QA and regression testing using Selenium, reducing testing cycle time by approximately 30%",
                                "Built Python-based image processing solutions during hackathons to address parking and infrastructure challenges"
                        )
                )
        );

        List<Project> projects_masters = List.of(
                new Project(
                        "SQL Compiler",
                        "Java",
                        "Built a SQL compiler that processes EMF/MF queries and generates executable Java programs that produce optimized tabular outputs"
                ),
                new Project(
                        "Calorie & Water Tracker",
                        "ReactJS, NodeJS, Mongo DB",
                        "Developed a full-stack web application to track daily calorie intake and water consumption with persistent user data"
                ),
                new Project(
                        "Nearby Events & Places Platform",
                        "NodeJS, HTML, CSS",
                        "Created a location-based platform that recommends nearby events and places based on user interests and geographic location"
                )

        );

        List<Project> projects_bachelors = List.of(
                new Project(
                        "Image Processing Attendance System",
                        "Python, OpenCV, SQL",
                        "Hackathon project that analyzed classroom images to detect attendance and report absentee data to stakeholders"
                ),
                new Project("Expense Updater",
                        "Java, Android, Mongo DB",
                        "Developed an Android application using Java that allows users to create custom tables to track expenses, inventory, attendance, and other data for personal and small business use")
        );

        List<Education> education = List.of(
                new Education(
                        "Stevens Institute of Technology",
                        "Master of Science in Computer Science",
                        "Hoboken, NJ",
                        "2020",
                        "3.90",
                        projects_masters
                ),
                new Education(
                        "Institute of Technology and Management (ITM Universe)",
                        "Bachelor of Engineering in Computer Engineering",
                        "Gujarat, India",
                        "2018",
                        "3.90",
                        projects_bachelors
                )
        );

        List<SkillCategory> skills = List.of(
                new SkillCategory(
                        "Programming Languages",
                        List.of("Java (Advanced)", "Python", "C#", "Swift", "Objective-C", "JavaScript", "HTML", "CSS")
                ),
                new SkillCategory(
                        "Frameworks & Backend",
                        List.of("Spring Boot", "Spring MVC", "Hibernate", "Microservices", "REST APIs", "Vapor", ".NET")
                ),
                new SkillCategory(
                        "Frontend & Full Stack",
                        List.of("ReactJS", "NodeJS", "Java MVC", "Swift UI")
                ),
                new SkillCategory(
                        "Databases",
                        List.of("PostgreSQL", "MySQL", "SQL", "MongoDB", "Snowflake", "Data Lake")
                ),
                new SkillCategory(
                        "Cloud & DevOps",
                        List.of("AWS", "Docker", "CI/CD", "Git")
                ),
                new SkillCategory(
                        "Testing & Automation",
                        List.of("Selenium", "Unit Testing", "Production Support")
                ),
                new SkillCategory(
                        "Methodologies & Expertise",
                        List.of("System Design", "Agile", "Scrum", "Distributed Systems")
                ),
                new SkillCategory(
                        "Certifications",
                        List.of("AWS Developer Associate", "Advanced Java Training", "Android Training")
                )
        );

        return new Portfolio(profile, experience, education, skills);
    }
}
