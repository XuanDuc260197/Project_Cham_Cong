package com.example.demo.Service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloSpringBoot {
    @GetMapping("/Hello")
    String hello(){
        return "Xin chào SpringBoot";
    }
}
