package com.example.InsuranceBack.controller;

import com.example.InsuranceBack.model.Claim;
import com.example.InsuranceBack.model.ClaimRequest;
import com.example.InsuranceBack.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "*")
public class ClaimController {

    @Autowired private ClaimService claimService;

    // --- UPDATED SUBMIT METHOD (JSON BODY) ---
    @PostMapping("/submit")
    public Claim submit(@RequestBody ClaimRequest request) {
        return claimService.submitClaim(
                request.getUserId(),
                request.getPolicyId(),
                request.getAmount(),
                request.getReason()
        );
    }

    // --- Meethi irukura methods ---

    @GetMapping("/user/{userId}")
    public List<Claim> getUserClaims(@PathVariable Long userId) {
        return claimService.getUserClaims(userId);
    }

    @GetMapping("/admin/pending")
    public List<Claim> getPendingClaims() {
        return claimService.getPendingClaims();
    }

    @PutMapping("/approve/{id}")
    public Claim approve(@PathVariable Long id) {
        return claimService.approveClaim(id);
    }

    @PutMapping("/reject/{id}")
    public Claim reject(@PathVariable Long id) {
        return claimService.rejectClaim(id);
    }
}