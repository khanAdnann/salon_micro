package com.serviceoffering.serviceimpl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.serviceoffering.model.ServiceOffer;
import com.serviceoffering.payload.dto.CategoryDto;
import com.serviceoffering.payload.dto.SalonDto;
import com.serviceoffering.payload.dto.ServiceDto;
import com.serviceoffering.repository.ServiceOfferRepo;
import com.serviceoffering.service.SalonOfferService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalonOfferServiceImpl implements SalonOfferService {

    private final ServiceOfferRepo serviceOfferRepo;

    @Override
    public ServiceOffer createService(SalonDto SalonDto, CategoryDto categoryDto, ServiceDto serviceDto) {
        ServiceOffer serviceOffer = new ServiceOffer();
        serviceOffer.setName(serviceDto.getName());
        serviceOffer.setDescription(serviceDto.getDescription());
        serviceOffer.setPrice(serviceDto.getPrice());
        serviceOffer.setValidity(serviceDto.getValidity());
        serviceOffer.setSalonId(SalonDto.getId());
        serviceOffer.setImage(serviceDto.getImage());
        serviceOffer.setCategoryId(categoryDto.getId());
        serviceOffer.setDuration(serviceDto.getDuration());
        return serviceOfferRepo.save(serviceOffer);
    }

    @Override
    public ServiceOffer updateService(Long id, ServiceOffer serviceOffer) {
        ServiceOffer existingServiceOffer = serviceOfferRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
        if (existingServiceOffer != null) {
            existingServiceOffer.setName(serviceOffer.getName());
            existingServiceOffer.setDescription(serviceOffer.getDescription());
            existingServiceOffer.setPrice(serviceOffer.getPrice());
            existingServiceOffer.setValidity(serviceOffer.getValidity());
            existingServiceOffer.setImage(serviceOffer.getImage());
            existingServiceOffer.setDuration(serviceOffer.getDuration());
            return serviceOfferRepo.save(existingServiceOffer);
        }

        throw new UnsupportedOperationException("Unimplemented method 'updateService'");
    }

    @Override
    public Set<ServiceOffer> getAllServicesBySalonId(Long salonId, Long categoryId) throws RuntimeException {

        Set<ServiceOffer> serviceOffers = serviceOfferRepo.findBySalonId(salonId);
        if (categoryId != null) {
            serviceOffers = serviceOffers.stream().filter(serviceOffer -> serviceOffer.getCategoryId() != null &&
                    serviceOffer.getCategoryId() == categoryId).collect(Collectors.toSet());
        }

        return serviceOffers;
    }

    @Override
    public Set<ServiceOffer> getAllServicesByIds(Set<Long> serviceIds) {
        List<ServiceOffer> serviceOffers = serviceOfferRepo.findAllById(serviceIds);
        return serviceOffers.stream().collect(Collectors.toSet());
    }

    @Override
    public ServiceOffer getServiceById(Long id) throws RuntimeException {
        ServiceOffer serviceOffer = serviceOfferRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
        return serviceOffer;
    }

}
