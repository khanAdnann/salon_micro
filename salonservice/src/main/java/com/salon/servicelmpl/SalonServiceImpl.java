package com.salon.servicelmpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.salon.model.Salon;
import com.salon.payload.dto.SalonDto;
import com.salon.payload.dto.UserDto;
import com.salon.repository.SalonRepository;
import com.salon.service.SalonService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;


    @Override
    public Salon createSalon(SalonDto salon, UserDto user) throws Exception {
      Salon newSalon = new Salon();
      newSalon.setName(salon.getName());
        newSalon.setAddress(salon.getAddress());
        newSalon.setPhoneNumber(salon.getPhoneNumber());
        newSalon.setEmail(salon.getEmail());
        newSalon.setCity(salon.getCity());
        newSalon.setImageUrl(salon.getImageUrl());
        newSalon.setOwnerId(user.getId());
        newSalon.setOpenTime(salon.getOpenTime());
        newSalon.setCloseTime(salon.getCloseTime());
        return salonRepository.save(newSalon);
    }

    @Override
    public Salon updateSalon(Long salonId, SalonDto salon, UserDto user) throws Exception {
        // TODO Auto-generated method stub
        Salon existingSalon = salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not found with id: " + salonId));
            if (!existingSalon.getOwnerId().equals(user.getId()) && existingSalon.getOwnerId() != null) {
                throw new Exception("Unauthorized to update this salon");
            }else{
                existingSalon.setName(salon.getName());
                existingSalon.setAddress(salon.getAddress());
                existingSalon.setPhoneNumber(salon.getPhoneNumber());
                existingSalon.setEmail(salon.getEmail());
                existingSalon.setCity(salon.getCity());
                existingSalon.setOpenTime(salon.getOpenTime());
                existingSalon.setCloseTime(salon.getCloseTime());
                existingSalon.setImageUrl(salon.getImageUrl());  
                return salonRepository.save(existingSalon);
            }
    }

    @Override
    public void deleteSalon(Long salonId, UserDto user) throws Exception {
            Salon existingSalon = salonRepository.findById(salonId)
                    .orElseThrow(() -> new Exception("Salon not found with id: " + salonId));
                if (!existingSalon.getOwnerId().equals(user.getId()) && existingSalon.getOwnerId() != null ) {
                    throw new Exception("Unauthorized to delete this salon");
                }else{
                    salonRepository.delete(existingSalon);
                }
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        // TODO Auto-generated method stub
         return salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not found with id: " + salonId));
               
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) throws Exception {
        // TODO Auto-generated method stub
        Salon salon = salonRepository.findByOwnerId(ownerId);
        if(salon == null){
            throw new Exception("Salon not found for owner id: " + ownerId);
        }
        return salon;
    }

    @Override
    public List<Salon> searchSalonByCity(String city) throws Exception {
        // TODO Auto-generated method stub
         List<Salon> salons = salonRepository.searchSalons(city);
        if(salons.isEmpty()){
            throw new Exception("No salons found in city: " + city);
    }else{
        return salons;
    }
    }

    @Override
    public List<Salon> getAllSalons() {
        List<Salon> salons = salonRepository.findAll();
        if(salons.isEmpty()){
            throw new RuntimeException("No salons found");
        }
        return salons;
    }

}
