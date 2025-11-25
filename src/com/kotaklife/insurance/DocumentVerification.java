package com.kotaklife.insurance;

public class DocumentVerification {
    public static void verify(String policyHolder, int policyId) {
        System.out.println("Verifying documents for " + policyHolder + " (Policy ID: " + policyId + ")...");
        try {
            Thread.sleep(2000); // Simulating delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Document verification completed for " + policyHolder);
    }
}
