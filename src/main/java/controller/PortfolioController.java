package com.portfolio.api.controller;
import com.portfolio.api.model.Profile;
import com.portfolio.api.model.Project;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.portfolio.api.model.Skill;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    @GetMapping("/hello")
    public String hello() { return "Hello from Spring Boot!"; }

    @GetMapping("/profile")
    public Profile getProfile() {
        return new Profile(
                "Neha",
                "Java Developer",
                "nmkulkarni2005@gmail.com",
                "Pune"
        );
    }
    @GetMapping("/skills")
    public List<Skill> getSkills() {
        List<Skill> skills = new ArrayList<>();

        skills.add(new Skill("Java", "Backend", 4));
        skills.add(new Skill("Spring Boot", "Backend", 3));
        skills.add(new Skill("REST APIs", "Backend", 3));
        skills.add(new Skill("MySQL", "Database", 4));
        skills.add(new Skill("Git", "Version Control", 3));

        return skills;
    }
    @GetMapping("/projects")
    public List<Project> getProjects() {
        List<Project> projects = new ArrayList<>();

        projects.add(new Project(
                "Portfolio API",
                "A REST API built with Spring Boot to showcase my professional profile",
                List.of("Java", "Spring Boot", "REST API", "Maven"),
                "https://github.com"
        ));

        projects.add(new Project(
                "E-commerce Website",
                "Full-stack online shopping platform with payment integration",
                List.of("Java", "Spring Boot", "MySQL", "HTML", "CSS"),
                "https://github.com"
        ));

        projects.add(new Project(
                "Task Manager",
                "Simple task management app with CRUD operations",
                List.of("Java", "Spring Boot", "REST API"),
                "https://github.com"
        ));

        return projects;
    }


    }
