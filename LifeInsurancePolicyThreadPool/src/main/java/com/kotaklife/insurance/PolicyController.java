package com.kotaklife.insurance;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.kotaklife.insurance.PolicyProcessorService;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    @Autowired
    private PolicyProcessorService policyProcessorService;

    @PostMapping("/apply")
    public String applyPolicy(@RequestParam String policyHolder, @RequestParam int policyId) {
        policyProcessorService.processPolicy(policyHolder, policyId);
        return "Policy application submitted successfully!";
    }
}
