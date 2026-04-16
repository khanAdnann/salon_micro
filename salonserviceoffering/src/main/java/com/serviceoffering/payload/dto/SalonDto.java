package com.serviceoffering.payload.dto;
import java.time.LocalTime;
import java.util.List;

import lombok.Data;

@Data
public class SalonDto {

private Long id;    
private String name;
private String address;
private String phoneNumber;
private String email;       
private String city;
private List<String> imageUrl;
private Long ownerId;
private LocalTime openTime;
private LocalTime closeTime;

}
