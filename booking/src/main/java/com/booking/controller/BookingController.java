package com.booking.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.booking.mapper.BookingMapper;
import com.booking.model.Booking;
import com.booking.model.BookingStatus;
import com.booking.model.SalonReport;
import com.booking.payload.dto.BookingDto;
import com.booking.payload.dto.BookingRequest;
import com.booking.payload.dto.BookingSlotDto;
import com.booking.payload.dto.SalonDto;
import com.booking.payload.dto.ServiceDto;
import com.booking.payload.dto.UserDto;
import com.booking.service.BookingService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

  private final BookingService bookingService;


  @PostMapping
  public ResponseEntity<Booking> createBooking(@RequestParam(required = false) Long salonId, @RequestBody BookingRequest bookingRequest)
      throws Exception {
    UserDto user = new UserDto();
    user.setId(1L);

  SalonDto salon = new SalonDto();
  salon.setId(1L);
  salon.setOpenTime(LocalTime.now());
  salon.setCloseTime(LocalTime.now().plusHours(12));

    Set<ServiceDto> serviceDTOSet = new HashSet<>();

    ServiceDto serviceDTO = new ServiceDto();
    serviceDTO.setId(1L);
    serviceDTO.setPrice(399);
    serviceDTO.setDuration(45);
    serviceDTO.setName("Hair cut for men");

    serviceDTOSet.add(serviceDTO);

    Booking booking = bookingService.CreateBooking(bookingRequest, user, salon, serviceDTOSet);

    return ResponseEntity.ok(booking);
  }

  @GetMapping("/salon")
  public ResponseEntity<Set<BookingDto>> getBookingbyCustomer() {

    List<Booking> bookings = bookingService.getBookingsBysalon(1L);

    return ResponseEntity.ok(getBookingDTOs(bookings));

  }

  private Set<BookingDto> getBookingDTOs(List<Booking> bookings) {
    return bookings.stream()
        .map(booking -> {
          return BookingMapper.toBookingDto(booking);
        })
        .collect(Collectors.toSet());
  }

  @GetMapping("/{bookingId}")
  public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId) throws Exception {
    Booking booking = bookingService.getBookingById(bookingId);
    return ResponseEntity.ok(BookingMapper.toBookingDto(booking));
  }

  @PutMapping("/{bookingId}/{status}")
  public ResponseEntity<BookingDto> updateBooking(@PathVariable Long bookingId, @RequestParam BookingStatus status)
      throws Exception {
    Booking booking = bookingService.updateBooking(bookingId, status);
    return ResponseEntity.ok(BookingMapper.toBookingDto(booking));
  }

  @GetMapping("/slots/salon/{salonId}/date/{date}")
  public ResponseEntity<List<BookingSlotDto>> getBookedSlot(
      @PathVariable Long salonId,
      @RequestParam (required =false )LocalDate date) throws Exception {

    List<Booking> bookings = bookingService.getBookingByDate(date, salonId);

    List<BookingSlotDto> slotsDTOs = bookings.stream()
        .map(booking -> {
          BookingSlotDto slotDTO = new BookingSlotDto();
          slotDTO.setStartTime(booking.getStartTime());
          slotDTO.setEndTime(booking.getEndTime());
          return slotDTO;
        })
        .collect(Collectors.toList());

    return ResponseEntity.ok(slotsDTOs);
  }


@GetMapping("/report")
public ResponseEntity<SalonReport> getSalonReport() throws Exception {

    SalonReport report = bookingService.getSalonReport(1L);

    return ResponseEntity.ok(report);
}

}
