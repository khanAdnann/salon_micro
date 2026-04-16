package com.serviceoffering.service;

import java.util.Set;

import com.serviceoffering.model.ServiceOffer;
import com.serviceoffering.payload.dto.CategoryDto;
import com.serviceoffering.payload.dto.SalonDto;
import com.serviceoffering.payload.dto.ServiceDto;


public interface SalonOfferService {

    ServiceOffer createService(SalonDto SalonDto,CategoryDto categoryDto,ServiceDto serviceDto);

    ServiceOffer updateService(Long id, ServiceOffer serviceOffer) throws RuntimeException;

    Set<ServiceOffer> getAllServicesBySalonId(Long salonId,Long categoryId);

    Set<ServiceOffer> getAllServicesByIds(Set<Long> serviceIds);

    ServiceOffer getServiceById(Long id) throws RuntimeException;

    
    
}
