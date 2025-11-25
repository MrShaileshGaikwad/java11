package com.kotaklife.insurance;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    public void sendNotification(String policyHolder, String message) {
        System.out.println("📩 Sending notification to " + policyHolder + ": " + message);
    }
}
