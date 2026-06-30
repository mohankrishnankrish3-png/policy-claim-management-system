package com.example.InsuranceBack.controller;

import com.example.InsuranceBack.model.Policy;
import com.example.InsuranceBack.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin(origins = "*")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    // Create Policy -> POST http://localhost:8080/api/policies/add
    @PostMapping("/add")
    public Policy addPolicy(@RequestBody Policy policy) {
        return policyService.createPolicy(policy);
    }

    // View Policies -> GET http://localhost:8080/api/policies
    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }
}