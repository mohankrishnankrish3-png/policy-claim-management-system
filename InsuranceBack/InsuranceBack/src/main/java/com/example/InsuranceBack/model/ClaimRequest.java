package com.example.InsuranceBack.model;

import lombok.Data;

@Data
public class ClaimRequest {
    private Long userId;
    private Long policyId;
    private Double amount;
    private String reason;
}