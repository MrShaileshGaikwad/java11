package com.kotaklife.insurance;

public class NotificationService {
    public static void sendNotification(String policyHolder, String message) {
        System.out.println("Sending notification to " + policyHolder + ": " + message);
    }
}
