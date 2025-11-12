package com.example.foodwastemanager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Donation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String foodName;
    private String quantity;
    private String address;
    private LocalDateTime expiryDateTime;
    private String status = "AVAILABLE"; // AVAILABLE, CLAIMED

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private User donor;

    @OneToOne(mappedBy = "donation", cascade = CascadeType.ALL)
    private Claim claim;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getFoodName(){return foodName;}
    public void setFoodName(String foodName){this.foodName=foodName;}
    public String getQuantity(){return quantity;}
    public void setQuantity(String quantity){this.quantity=quantity;}
    public String getAddress(){return address;}
    public void setAddress(String address){this.address=address;}
    public LocalDateTime getExpiryDateTime(){return expiryDateTime;}
    public void setExpiryDateTime(LocalDateTime expiryDateTime){this.expiryDateTime=expiryDateTime;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public User getDonor(){return donor;}
    public void setDonor(User donor){this.donor=donor;}
    public Claim getClaim(){return claim;}
    public void setClaim(Claim claim){this.claim=claim;}
}
