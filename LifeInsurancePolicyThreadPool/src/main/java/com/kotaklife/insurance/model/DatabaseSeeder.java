package com.kotaklife.insurance.model;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(PolicyRepository policyRepository) {
        return args -> {
            if (policyRepository.count() == 0) {
                for (int i = 1; i <= 100; i++) {
                    Policy policy = new Policy(
                        "POL" + UUID.randomUUID().toString().substring(0, 8),
                        "Customer " + i,
                        getRandomPolicyType(),
                        new BigDecimal(new Random().nextInt(50000) + 10000),
                        LocalDate.now(),
                        LocalDate.now().plusYears(10)
                    );
                    policyRepository.save(policy);
                }
                System.out.println("✅ Inserted 100 dummy policies.");
            } else {
                System.out.println("✅ Policies already exist, skipping dummy data insertion.");
            }
        };
    }

    private String getRandomPolicyType() {
        String[] types = {"Term Life", "Whole Life", "Endowment", "ULIP"};
        return types[new Random().nextInt(types.length)];
    }
}
