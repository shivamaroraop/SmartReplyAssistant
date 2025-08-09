package com.emailgen.email_gen.Controllers;

import com.emailgen.email_gen.Entity.EmailRequest;
import com.emailgen.email_gen.Services.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/email")
public class EmailGenControllers {
    @Autowired
    GeminiService geminiService;
    @PostMapping
    public Mono<String> getEmail(@RequestBody EmailRequest emailRequest) {
      return  geminiService.generateEmail(emailRequest);
    }
}
