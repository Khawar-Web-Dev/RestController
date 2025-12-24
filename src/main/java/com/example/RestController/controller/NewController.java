package com.example.RestController.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class  NewController {

    @GetMapping("/hello")
    public String HelloWorld() {
        return "Hello World";
    }
}
