package com.kotaklife.insurance;

import java.util.Random;

public class PremiumCalculator {
    public static double calculate(int policyId) {
        double premium = 5000 + new Random().nextInt(20000); // Generating random premium
        System.out.println("Calculated premium for Policy ID " + policyId + ": ₹" + premium);
        return premium;
    }
}
