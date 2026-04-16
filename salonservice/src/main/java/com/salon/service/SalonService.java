package com.salon.service;

import java.util.List;

import com.salon.model.Salon;
import com.salon.payload.dto.SalonDto;
import com.salon.payload.dto.UserDto;

public interface SalonService {

    Salon createSalon(SalonDto salon, UserDto user) throws Exception;

    Salon updateSalon(Long salonId, SalonDto salon, UserDto user) throws Exception;

    void deleteSalon(Long salonId, UserDto user) throws Exception;

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId) throws Exception;

    List<Salon> searchSalonByCity(String city) throws Exception;

    List<Salon> getAllSalons() throws Exception;

}
