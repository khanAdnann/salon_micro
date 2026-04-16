package com.serviceoffering.payload.dto;


import lombok.Data;


@Data
public class ServiceDto {

    
    private Long id;

    private String Name;

    private String description;

    private int price;

    private String validity;

    private Long salonId;

    private String image;

    private Long category;

    private int duration;
}
