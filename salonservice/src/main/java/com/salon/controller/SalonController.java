package com.salon.controller;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.salon.mapper.SalonMapper;
import com.salon.model.Salon;
import com.salon.payload.dto.SalonDto;
import com.salon.payload.dto.UserDto;
import com.salon.service.SalonService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;


    @PostMapping("/create")
    public ResponseEntity<SalonDto> createSalon(@RequestBody @Valid SalonDto salonDto) throws Exception {
        UserDto userDto = new UserDto();
        userDto.setId(1L); // Simulating user ID, replace with actual user authentication logic
        Salon salon = salonService.createSalon(salonDto, userDto);
        SalonDto createdSalonDto = SalonMapper.toDto(salon);
        return ResponseEntity.ok(createdSalonDto);   
    }


    @PatchMapping("/update/{salonId}")
    public ResponseEntity<SalonDto> updateSalon(@PathVariable("salonId") Long salonId, @RequestBody SalonDto salonDto) throws Exception {
        UserDto userDto = new UserDto();
        userDto.setId(1L); // Simulating user ID, replace with actual user authentication logic
        Salon updatedSalon = salonService.updateSalon(salonId, salonDto, userDto);
        SalonDto updatedSalonDto = SalonMapper.toDto(updatedSalon);
        return ResponseEntity.ok(updatedSalonDto);   
    }

    @DeleteMapping("/delete/{salonId}")
    public ResponseEntity<String> deleteSalon(@PathVariable("salonId") Long salonId) throws Exception {
        System.out.println("Deleting salon with ID: " + salonId);
        UserDto userDto = new UserDto();
        userDto.setId(1L); // Simulating user ID, replace with actual user authentication logic
        salonService.deleteSalon(salonId, userDto);

        return ResponseEntity.ok("Salon deleted successfully");
    }

    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDto> getSalonById(@PathVariable("salonId") Long salonId) throws Exception {
        Salon salon = salonService.getSalonById(salonId);
        SalonDto salonDto = SalonMapper.toDto(salon);
        return ResponseEntity.ok(salonDto);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<SalonDto>> getSalonByOwnerId(@PathVariable("ownerId") Long ownerId) throws Exception {
        Salon salon = salonService.getSalonByOwnerId(ownerId);
        SalonDto salonDto = SalonMapper.toDto(salon);
        return ResponseEntity.ok(List.of(salonDto));
    }

    @GetMapping("/Search")
    public ResponseEntity<List<SalonDto>> searchSalonByCity(@RequestParam String city) throws Exception {
        List<Salon> salons = salonService.searchSalonByCity(city);
        List<SalonDto> salonDtos = salons.stream()
                .map(SalonMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(salonDtos);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SalonDto>> getAllSalons() throws Exception {
        List<Salon> salons = salonService.getAllSalons();
        List<SalonDto> salonDtos = salons.stream()
                .map(SalonMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(salonDtos);
    }

   

}
