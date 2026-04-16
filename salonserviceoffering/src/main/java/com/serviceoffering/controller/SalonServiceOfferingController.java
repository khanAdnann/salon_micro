package com.serviceoffering.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.serviceoffering.model.ServiceOffer;
import com.serviceoffering.payload.dto.CategoryDto;
import com.serviceoffering.payload.dto.SalonDto;
import com.serviceoffering.payload.dto.ServiceDto;
import com.serviceoffering.serviceimpl.SalonOfferServiceImpl;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/service-offering/salon-owner")
@RequiredArgsConstructor
public class SalonServiceOfferingController {

private final SalonOfferServiceImpl salonOfferService;

    @PostMapping("/create")
    public ResponseEntity<ServiceOffer> createService(@RequestBody ServiceDto serviceDto){

        SalonDto salonDto = new SalonDto();
        salonDto.setId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(serviceDto.getCategory());

         ServiceOffer serviceOffer = salonOfferService.createService(salonDto, categoryDto, serviceDto);

        return ResponseEntity.ok(serviceOffer);

    }

    @PostMapping("/id")
    public ResponseEntity<ServiceOffer> Update(@PathVariable Long id, @RequestBody  ServiceOffer serviceOffer  ){

        SalonDto salonDto = new SalonDto();
        salonDto.setId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);

         ServiceOffer ServiceOffer = salonOfferService.updateService(id, serviceOffer);

        return ResponseEntity.ok(ServiceOffer);

    }

    

}
