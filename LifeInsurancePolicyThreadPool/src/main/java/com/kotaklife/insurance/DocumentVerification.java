package com.kotaklife.insurance;

import org.springframework.stereotype.Service;

@Service
public class DocumentVerification {
    public void verify(String policyHolder, int policyId) {
        System.out.println("Verifying documents for " + policyHolder + " (Policy ID: " + policyId + ")...");
        try {
            Thread.sleep(2000); // Simulate verification delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Document verification completed for " + policyHolder);
    }
}
