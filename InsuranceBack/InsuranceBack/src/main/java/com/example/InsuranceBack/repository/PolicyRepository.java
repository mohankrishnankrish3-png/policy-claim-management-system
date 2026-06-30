package com.example.InsuranceBack.repository;

import com.example.InsuranceBack.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    // Basic methods like save() and findAll() are already here automatically
}