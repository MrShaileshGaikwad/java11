package com.kotaklife.insurance;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PolicyProcessor {
    private static final int THREAD_POOL_SIZE = 5;
    private static ExecutorService executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

    public static void processPolicy(String policyHolder, int policyId) {
        executor.submit(new PolicyTask(policyHolder, policyId));
    }

    public static void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
}
