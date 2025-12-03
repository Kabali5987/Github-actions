package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/dummy api")
    public String home() {
        return "Hello from Spring Boot + GitHub Actions (Gradle)!";
    }
}
