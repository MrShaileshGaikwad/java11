package com.kotaklife.insurance;

public class PolicyTask implements Runnable {
    private String policyHolder;
    private int policyId;

    public PolicyTask(String policyHolder, int policyId) {
        this.policyHolder = policyHolder;
        this.policyId = policyId;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " processing Policy: " + policyId + " for " + policyHolder);

        // Simulating policy processing steps
        DocumentVerification.verify(policyHolder, policyId);
        double premium = PremiumCalculator.calculate(policyId);
        NotificationService.sendNotification(policyHolder, "Your policy is approved with a premium of ₹" + premium);
        
        System.out.println(Thread.currentThread().getName() + " completed Policy: " + policyId);
    }
}

