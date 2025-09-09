package com.sandeep.controller;

import com.sandeep.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mail")
public class MailController {

    @Autowired
    private MailService mailService;

    @GetMapping("/test")
    public String sendTestEmail() {
        mailService.sendEmail("2200032013cseh@gmail.com", "Test Email", "Hello from Spring Boot!");
        return "Mail Sent!";
    }
}
