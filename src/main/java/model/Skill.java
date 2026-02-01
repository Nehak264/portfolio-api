package com.portfolio.api.model;

public class Skill {
    private String name;
    private String category;
    private int proficiencyLevel;

    // Constructor
    public Skill(String name, String category, int proficiencyLevel) {
        this.name = name;
        this.category = category;
        this.proficiencyLevel = proficiencyLevel;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getProficiencyLevel() {
        return proficiencyLevel;
    }
}
