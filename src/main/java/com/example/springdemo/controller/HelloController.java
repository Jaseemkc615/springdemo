package com.example.springdemo.controller;

import com.example.springdemo.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final GreetingService greetingService;

    public HelloController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }
    @GetMapping("/hello")
    public String getGreeting() {
        return greetingService.getGreeting();
    }
}
