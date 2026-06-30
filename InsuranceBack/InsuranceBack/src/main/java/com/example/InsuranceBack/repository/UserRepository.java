package com.example.InsuranceBack.repository;

import com.example.InsuranceBack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Email vachu user ah kandupidika
    User findByEmail(String email);
}