package com.funny.demoo.service;

import org.springframework.stereotype.Service;

@Service("smsService")
public class SmsService implements NotificationService {
    
    @Override
    public void sendNotification(String message) {
        System.out.println("📱 SMS sent: " + message);
    }
}