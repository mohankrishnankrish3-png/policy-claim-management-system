package com.example.InsuranceBack.service;

import com.example.InsuranceBack.model.Claim;
import com.example.InsuranceBack.model.Policy;
import com.example.InsuranceBack.model.User;
import com.example.InsuranceBack.repository.ClaimRepository;
import com.example.InsuranceBack.repository.PolicyRepository;
import com.example.InsuranceBack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClaimService {

    @Autowired private ClaimRepository claimRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PolicyRepository policyRepository;

    // --- LOGIC 1: Submit Claim ---
    public Claim submitClaim(Long userId, Long policyId, Double amount, String reason) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Policy policy = policyRepository.findById(policyId).orElseThrow(() -> new RuntimeException("Policy not found"));

        // LOGIC CHECK: Kekkura kaasu, Policy limit ah vida adhigama irukka?
        if (amount > policy.getMaxCoverageAmount()) {
            throw new RuntimeException("Claim amount exceeds Policy Coverage Limit!");
        }

        Claim claim = new Claim();
        claim.setUser(user);
        claim.setPolicy(policy);
        claim.setClaimAmount(amount);
        claim.setReason(reason);
        claim.setDate(LocalDate.now()); // Innaiki date automatic ah set aagidum
        claim.setStatus("PENDING"); // Default status PENDING

        return claimRepository.save(claim);
    }

    // --- LOGIC 2: Admin Actions ---
    public List<Claim> getPendingClaims() {
        return claimRepository.findByStatus("PENDING");
    }

    public Claim approveClaim(Long claimId) {
        Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("APPROVED"); // Change Status
        return claimRepository.save(claim);
    }

    public Claim rejectClaim(Long claimId) {
        Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("REJECTED"); // Change Status
        return claimRepository.save(claim);
    }

    // --- User History ---
    public List<Claim> getUserClaims(Long userId) {
        return claimRepository.findByUserId(userId);
    }
}