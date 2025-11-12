package com.example.foodwastemanager.controller;

import com.example.foodwastemanager.repository.DonationRepository;
import com.example.foodwastemanager.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    private final UserRepository userRepository;
    private final DonationRepository donationRepository;
    public AdminController(UserRepository userRepository, DonationRepository donationRepository){
        this.userRepository = userRepository;
        this.donationRepository = donationRepository;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model){
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("donations", donationRepository.findAll());
        return "admin-dashboard";
    }
}
