package com.booking.mapper;

import com.booking.model.Booking;
import com.booking.payload.dto.BookingDto;

public class BookingMapper {

    public static BookingDto toBookingDto(Booking booking) {
        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCustomerId(booking.getCustomerId());
        bookingDto.setStartTime(booking.getStartTime());
        bookingDto.setEndTime(booking.getEndTime());
        bookingDto.setServiceIds(booking.getServiceIds());
        bookingDto.setStatus(booking.getStatus());
        bookingDto.setTotalPrice(booking.getTotalPrice());
        bookingDto.setSalonId(booking.getSalonId());

        return bookingDto;
    }

    
}
