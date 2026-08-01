package com.werkstudentradar.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World! Our API is live!";
    }

    // Next up: a dynamic endpoint using @RequestParam,
    // e.g. GET /greet?name=YourName

}
