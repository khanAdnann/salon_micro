package com.serviceoffering.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity(name = "salon_offers")
@Data
public class ServiceOffer {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable =false)
    private String Name;

    @Column(nullable =false)
    private String description;

    @Column(nullable =false)
    private int price;

    @Column(nullable =false)
    private String validity;

    @Column(nullable =false)
    private Long salonId;

    @Column(nullable =false)
    private String image;

    @Column(nullable =false)
    private Long categoryId;

    @Column(nullable =false)
    private int duration; 
    
}
