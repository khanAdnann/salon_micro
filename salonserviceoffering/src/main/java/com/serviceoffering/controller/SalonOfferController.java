package com.serviceoffering.controller;

import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.serviceoffering.model.ServiceOffer;
import com.serviceoffering.serviceimpl.SalonOfferServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/service-offering")
@RequiredArgsConstructor
public class SalonOfferController {

    private final SalonOfferServiceImpl salonOfferService;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffer>> getServicesBySalonId(@PathVariable Long salonId,
            @RequestParam(required = false) @PathVariable Long categoryId) {

        Set<ServiceOffer> serviceOffers = salonOfferService.getAllServicesBySalonId(salonId, categoryId);

        return ResponseEntity.ok(serviceOffers);

    }

    @GetMapping("/{Id}")
    public ResponseEntity<ServiceOffer> getServicesById(@PathVariable Long Id) {

        ServiceOffer serviceOffers = salonOfferService.getServiceById(Id);

        return ResponseEntity.ok(serviceOffers);

    }

    @GetMapping("/list/{Ids}")
    public ResponseEntity<Set<ServiceOffer>> getServicesBySalonIds(@PathVariable Set<Long> Ids) {

        Set<ServiceOffer> serviceOffers = salonOfferService.getAllServicesByIds(Ids);

        return ResponseEntity.ok(serviceOffers);

    }
}
