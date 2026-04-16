package com.serviceoffering.repository;

import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.serviceoffering.model.ServiceOffer;
@Repository
public interface ServiceOfferRepo extends JpaRepository<ServiceOffer, Long> {

    Set<ServiceOffer> findBySalonId(Long salonId) throws RuntimeException;

    
} 
