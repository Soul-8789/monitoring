package com.example.syntheticmonitoring.controller;

import com.example.syntheticmonitoring.service.ApiTestFileGenerator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api-test")
public class ApiTestController {

    private final ApiTestFileGenerator generator;

    public ApiTestController(ApiTestFileGenerator generator) {
        this.generator = generator;
    }

    @PostMapping("/generate")
    public String generate() {
        generator.generate("api-test.json");
        return "API test file generated";
    }
}

