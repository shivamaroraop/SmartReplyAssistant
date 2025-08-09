package com.emailgen.email_gen.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {
    @GetMapping
    public String healthCheck() {
        return "Health is good";
    }

}
