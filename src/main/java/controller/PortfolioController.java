package com.portfolio.api.controller;
import com.portfolio.api.model.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }
    @GetMapping("/profile")
    public Profile getProfile() {
        return new Profile(
                "Neha",
                "Java Developer",
                "nmkulkarni2005@gmail.com",
                "Pune"
        );
    }
}