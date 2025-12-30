package com.example.Ec2_service;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {


    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot on AWS EC2!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }


    @GetMapping("/api/status")
    public Map<String, Object> status() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Spring Boot is running on EC2");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}
