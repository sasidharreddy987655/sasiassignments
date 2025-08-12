package com.funny.demoo.controller;

import com.funny.demoo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutowiredController {
    
    // Using @Autowired with @Qualifier to specify which implementation
    @Autowired
    @Qualifier("emailService")
    private NotificationService emailService;
    
    @Autowired
    @Qualifier("smsService")
    private NotificationService smsService;
    
    @GetMapping("/")
    public String home() {
        return "<h1>Spring Boot Lab - Exercise 1</h1>" +
               "<p><a href='/send-email?message=Hello'>Send Email</a></p>" +
               "<p><a href='/send-sms?message=Hello'>Send SMS</a></p>" +
               "<p><a href='/send-both?message=Hello'>Send Both</a></p>";
    }
    
    @GetMapping("/send-email")
    public String sendEmail(@RequestParam String message) {
        emailService.sendNotification(message);
        return "✅ Email notification sent: " + message;
    }
    
    @GetMapping("/send-sms") 
    public String sendSms(@RequestParam String message) {
        smsService.sendNotification(message);
        return "✅ SMS notification sent: " + message;
    }
    
    @GetMapping("/send-both")
    public String sendBoth(@RequestParam String message) {
        emailService.sendNotification(message);
        smsService.sendNotification(message);
        return "✅ Both notifications sent: " + message;
    }
}