package com.kotaklife.insurance;

public class PolicyApplication {
    public static void main(String[] args) {
        System.out.println("🚀 Starting Life Insurance Policy Processing System...");

        // Submitting multiple policy applications
        PolicyProcessor.processPolicy("Rahul Sharma", 1001);
        PolicyProcessor.processPolicy("Priya Verma", 1002);
        PolicyProcessor.processPolicy("Amit Kumar", 1003);
        PolicyProcessor.processPolicy("Neha Mehta", 1004);
        PolicyProcessor.processPolicy("Vikram Singh", 1005);
        PolicyProcessor.processPolicy("Pooja Roy", 1006);

        // Shutdown thread pool gracefully after tasks complete
        PolicyProcessor.shutdown();

        System.out.println("✅ All policies processed successfully!");
    }
}
