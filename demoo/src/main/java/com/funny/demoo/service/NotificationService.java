package com.funny.demoo.service;

public interface NotificationService {
    void sendNotification(String message);
}Step C: Create EmailServiceRight-click on com.funny.demoo.serviceNew → ClassName: EmailServiceAdd this code:package com.funny.demoo.service;

import org.springframework.stereotype.Service;

@Service("emailService")
public class EmailService implements NotificationService {
    
    @Override
    public void sendNotification(String message) {
        System.out.println("📧 Email sent: " + message);
    }
}