package com.salon.mapper;

import com.salon.model.Salon;
import com.salon.payload.dto.SalonDto;

public class SalonMapper {

    public static SalonDto toDto(Salon salon) {
        if (salon == null) {
            return null;
        }
        SalonDto dto = new SalonDto();
        dto.setId(salon.getId());
        dto.setName(salon.getName());
        dto.setAddress(salon.getAddress());
        dto.setPhoneNumber(salon.getPhoneNumber());
        dto.setEmail(salon.getEmail());
        dto.setCity(salon.getCity());
        dto.setImageUrl(salon.getImageUrl());
        dto.setOwnerId(salon.getOwnerId());
        dto.setOpenTime(salon.getOpenTime());
        dto.setCloseTime(salon.getCloseTime());
        return dto;
    }

    public static Salon toEntity(SalonDto dto) {
        if (dto == null) {
            return null;
        }
        Salon salon = new Salon();
        salon.setId(dto.getId());
        salon.setName(dto.getName());
        salon.setAddress(dto.getAddress());
        salon.setPhoneNumber(dto.getPhoneNumber());
        salon.setEmail(dto.getEmail());
        salon.setCity(dto.getCity());
        salon.setImageUrl(dto.getImageUrl());
        salon.setOwnerId(dto.getOwnerId());
        salon.setOpenTime(dto.getOpenTime());
        salon.setCloseTime(dto.getCloseTime());
        return salon;
    }

}
