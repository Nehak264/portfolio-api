package com.portfolio.api.model;

import java.util.List;

public class Project {
    private String name;
    private String description;
    private List<String> technologies;
    private String githubUrl;


    public Project(String name, String description, List<String> technologies, String githubUrl) {
        this.name = name;
        this.description = description;
        this.technologies = technologies;
        this.githubUrl = githubUrl;
    }


    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public String getGithubUrl() {
        return githubUrl;
    }
}
