package com.example.InsuranceBack.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double claimAmount;
    private String reason;
    private String status; // "PENDING", "APPROVED", "REJECTED"
    private LocalDate date;

    // Yaaru Claim panra? (Relationship with User)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Endha Policy-ku claim panra? (Relationship with Policy)
    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;
}