package com.health.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Home working!";
    }

    @GetMapping("/test")
    public String test() {
        return "Backend is working!";
    }
}