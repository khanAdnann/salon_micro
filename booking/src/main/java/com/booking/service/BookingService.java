package com.booking.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.booking.model.Booking;
import com.booking.model.BookingStatus;
import com.booking.model.SalonReport;
import com.booking.payload.dto.BookingRequest;
import com.booking.payload.dto.SalonDto;
import com.booking.payload.dto.ServiceDto;
import com.booking.payload.dto.UserDto;

public interface BookingService {

    Booking CreateBooking (BookingRequest booking,UserDto userdto,SalonDto salonDto,Set<ServiceDto> serviceDtoSet) throws Exception;

    List<Booking> getBookingByCoustomer(Long customerId);

    List<Booking> getBookingsBysalon(Long salonId);

    Booking getBookingById(Long id)  throws Exception;

    Booking updateBooking(Long bookingId,BookingStatus status) throws Exception;

    Boolean cancelBooking(Long bookingId);

    List<Booking> getBookingByDate(LocalDate date,Long SalonId);

    SalonReport getSalonReport(Long salonId);
    

}