package com.example.InsuranceBack.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) // Oru username dhaan irukanum
    private String username;

    private String email;
    private String password;
    private String role; // Values: "ADMIN" or "USER"
}