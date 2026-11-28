package com.nr.aws_codepipeline_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello from Naruto Uzumaki to World from Spring Boot on AWS!";
    }

    @GetMapping("/version")
    public String version() {
        return "Version 1.0";
    }
}