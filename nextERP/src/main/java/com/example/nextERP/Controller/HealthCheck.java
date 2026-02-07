package com.example.nextERP.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/journal")
public class HealthCheck {

    @GetMapping("/entry")
    public String getEntry() {
        return "Hello Jyyournal!";
    }
}

