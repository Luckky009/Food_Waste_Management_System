package com.example.foodwastemanager.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private String role; // ROLE_ADMIN, ROLE_DONOR, ROLE_NGO

    // For donors: one-to-many donations
    @OneToMany(mappedBy = "donor", cascade = CascadeType.ALL)
    private List<Donation> donations;

    // getters and setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getEmail(){return email;}
    public void setEmail(String email){this.email=email;}
    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}
    public String getRole(){return role;}
    public void setRole(String role){this.role=role;}
    public List<Donation> getDonations(){return donations;}
    public void setDonations(List<Donation> donations){this.donations=donations;}
}
