package com.example.foodwastemanager.repository;

import com.example.foodwastemanager.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByStatus(String status);
    List<Donation> findByDonorId(Long donorId);
}
