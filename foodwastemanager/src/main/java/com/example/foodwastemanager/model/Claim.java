package com.example.foodwastemanager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Claim {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User ngo;

    @OneToOne
    @JoinColumn(name = "donation_id")
    private Donation donation;

    private LocalDateTime claimDate = LocalDateTime.now();

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public User getNgo(){return ngo;}
    public void setNgo(User ngo){this.ngo=ngo;}
    public Donation getDonation(){return donation;}
    public void setDonation(Donation donation){this.donation=donation;}
    public LocalDateTime getClaimDate(){return claimDate;}
    public void setClaimDate(LocalDateTime claimDate){this.claimDate=claimDate;}
}
