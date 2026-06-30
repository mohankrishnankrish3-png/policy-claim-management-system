package com.example.InsuranceBack.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyName;      // e.g., "Health Shield"
    private Double maxCoverageAmount; // e.g., 500000
    private Double premium;         // e.g., 5000
}