package com.example.InsuranceBack.repository;

import com.example.InsuranceBack.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    // 1. Oru User oda claims mattum edukka (My Claims)
    List<Claim> findByUserId(Long userId);

    // 2. Admin: Status vachi filter panna (Pending list paakka)
    List<Claim> findByStatus(String status);
}