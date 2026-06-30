package com.example.InsuranceBack.service;

import com.example.InsuranceBack.model.Policy;
import com.example.InsuranceBack.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    // 1. Create Policy (Admin use pannuvaaru)
    public Policy createPolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    // 2. Get All Policies (User paakka)
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }
}