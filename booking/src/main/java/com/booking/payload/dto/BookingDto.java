package com.booking.payload.dto;

import java.time.LocalDateTime;
import java.util.Set;

import com.booking.model.BookingStatus;

import lombok.Data;


@Data
public class BookingDto {

    private Long id;

    private Long salonId;

    private Long customerId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Set<Long> serviceIds;

    private BookingStatus status = BookingStatus.PENDING;

    private int totalPrice;

}
