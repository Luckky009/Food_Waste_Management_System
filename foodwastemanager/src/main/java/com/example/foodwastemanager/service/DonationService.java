package com.example.foodwastemanager.service;

import com.example.foodwastemanager.model.Donation;
import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.DonationRepository;
import java.util.List;
import java.util.Optional;

public class DonationService {
    private final DonationRepository donationRepository;
    public DonationService(DonationRepository donationRepository){
        this.donationRepository = donationRepository;
    }
    public Donation save(Donation donation){ return donationRepository.save(donation);}
    public List<Donation> findAvailable(){ return donationRepository.findByStatus("AVAILABLE");}
    public Optional<Donation> findById(Long id){ return donationRepository.findById(id);}
    public List<Donation> findByDonor(Long donorId){ return donationRepository.findByDonorId(donorId); }
}
