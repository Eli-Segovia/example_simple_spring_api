package com.segovia_eli.tutorials.spring.example_simple_spring_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// using spring mvc. tells spring that this is gonna handle some rest requests.
@RestController
public class HelloWorldController {

    // Grabs anything that goes to <host>:<port>/hello
    @GetMapping("/hello")
    public String hello() {
        return "<h1>Hello World!</h1>";
    }

}
