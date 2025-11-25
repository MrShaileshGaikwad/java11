package com.kotaklife.insurance;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class PremiumCalculator {
    public double calculate(int policyId) {
        double premium = 5000 + new Random().nextInt(20000); // Generate random premium
        System.out.println("Calculated premium for Policy ID " + policyId + ": ₹" + premium);
        return premium;
    }
}
