package com.kotaklife.insurance;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class PolicyProcessorService {

    @Autowired
    private DocumentVerification documentVerification;

    @Autowired
    private PremiumCalculator premiumCalculator;

    @Autowired
    private NotificationService notificationService;

    @Async("policyThreadPool")
    public void processPolicy(String policyHolder, int policyId) {
        System.out.println(Thread.currentThread().getName() + " Processing Policy ID: " + policyId);

        // Simulate policy processing
        documentVerification.verify(policyHolder, policyId);
        double premium = premiumCalculator.calculate(policyId);
        notificationService.sendNotification(policyHolder, "Your policy is approved with a premium of ₹" + premium);

        System.out.println(Thread.currentThread().getName() + " Completed Policy ID: " + policyId);
    }
}
