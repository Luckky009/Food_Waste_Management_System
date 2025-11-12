package com.example.foodwastemanager.controller;

import com.example.foodwastemanager.model.Claim;
import com.example.foodwastemanager.model.Donation;
import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.ClaimRepository;
import com.example.foodwastemanager.repository.DonationRepository;
import com.example.foodwastemanager.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ngo")
public class NgoController {

    private final DonationRepository donationRepository;
    private final ClaimRepository claimRepository;
    private final UserRepository userRepository;

    public NgoController(DonationRepository donationRepository, ClaimRepository claimRepository, UserRepository userRepository){
        this.donationRepository = donationRepository;
        this.claimRepository = claimRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/available")
    public String available(Model model){
        model.addAttribute("donations", donationRepository.findByStatus("AVAILABLE"));
        return "ngo-list";
    }

    @PostMapping("/claim/{id}")
    public String claim(@PathVariable Long id){
        Donation d = donationRepository.findById(id).orElse(null);
        if(d!=null && "AVAILABLE".equals(d.getStatus())){
            Claim claim = new Claim();
            // In real app: set NGO from logged-in user.
            claim.setDonation(d);
            d.setStatus("CLAIMED");
            claimRepository.save(claim);
            donationRepository.save(d);
        }
        return "redirect:/ngo/available";
    }
}
