package com.example.EmployeeManagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "This is Employee Management project local";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Employee Management project";
    }

    @GetMapping("/about")
    public String about() {
        return "Employee Management project - manage your employees easily";
    }
}
