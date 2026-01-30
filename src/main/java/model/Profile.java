package com.portfolio.api.model;

public class Profile {
    private String name;
    private String title;
    private String email;
    private String location;

    // Constructor
    public Profile(String name, String title, String email, String location) {
        this.name = name;
        this.title = title;
        this.email = email;
        this.location = location;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getEmail() {
        return email;
    }

    public String getLocation() {
        return location;
    }
}
