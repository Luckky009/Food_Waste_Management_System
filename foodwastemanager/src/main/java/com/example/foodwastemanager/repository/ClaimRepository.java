package com.example.foodwastemanager.repository;

import com.example.foodwastemanager.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}
