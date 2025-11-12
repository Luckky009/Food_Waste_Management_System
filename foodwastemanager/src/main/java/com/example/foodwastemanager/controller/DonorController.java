package com.example.foodwastemanager.controller;

import com.example.foodwastemanager.model.Donation;
import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.DonationRepository;
import com.example.foodwastemanager.repository.UserRepository;
import com.example.foodwastemanager.service.DonationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/donor")
public class DonorController {

    private final DonationRepository donationRepository;
    private final UserRepository userRepository;
    private final DonationService donationService;

    public DonorController(DonationRepository donationRepository, UserRepository userRepository){
        this.donationRepository = donationRepository;
        this.userRepository = userRepository;
        this.donationService = new DonationService(donationRepository);
    }

    @GetMapping("/add")
    public String addForm(Model model){
        model.addAttribute("donation", new Donation());
        return "donor-add";
    }

    @PostMapping("/add")
    public String submit(@ModelAttribute Donation donation){
        // In real app: set donor from logged-in user. Here kept simple.
        donation.setExpiryDateTime(LocalDateTime.now().plusDays(1));
        donationRepository.save(donation);
        return "redirect:/donor/list";
    }

    @GetMapping("/list")
    public String list(Model model){
        model.addAttribute("donations", donationRepository.findAll());
        return "donor-list";
    }
}
