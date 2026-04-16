package com.booking.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.booking.model.Booking;
import com.booking.model.BookingStatus;
import com.booking.model.SalonReport;
import com.booking.payload.dto.BookingRequest;
import com.booking.payload.dto.SalonDto;
import com.booking.payload.dto.ServiceDto;
import com.booking.payload.dto.UserDto;
import com.booking.repository.BookingRepository;
import com.booking.service.BookingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository repo;

    @Override
    public Booking CreateBooking(BookingRequest booking, UserDto user, SalonDto salon,
            Set<ServiceDto> serviceDtoSet) throws Exception {

        int totalDuration = serviceDtoSet.stream().mapToInt(ServiceDto::getDuration).sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isTimeSlotAvailable = isTimeSlotAvailable(salon, bookingStartTime, bookingEndTime);

        int totalPrice = serviceDtoSet.stream().mapToInt(ServiceDto::getPrice).sum();

        Set<Long> idList = serviceDtoSet.stream().map(ServiceDto::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salon.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return repo.save(newBooking);
    }

    public Boolean isTimeSlotAvailable(SalonDto salonDto, LocalDateTime bookingStartTime, LocalDateTime bookingEndTime)
            throws Exception {

        List<Booking> existingBookings = getBookingsBysalon(salonDto.getId());

        LocalDateTime salonOpenTime = salonDto.getOpenTime().atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = salonDto.getCloseTime().atDate(bookingStartTime.toLocalDate());

        if (bookingStartTime.isBefore(salonOpenTime) || bookingEndTime.isAfter(salonCloseTime)) {
            throw new Exception("Booking time must with salon's wokring hours");
        }

        for (Booking existingBooking : existingBookings) {
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            if (bookingStartTime.isBefore(existingBookingEndTime) && bookingEndTime.isAfter(existingBookingStartTime)) {
                throw new Exception("Slot is not avalible choose diff time");
            }

            if (bookingStartTime.isEqual(existingBookingStartTime) || bookingEndTime.isEqual(existingBookingEndTime)) {
                throw new Exception("Slot is not avalible choose diff time");
            }

        }

        return true;

    }

    @Override
    public List<Booking> getBookingByCoustomer(Long customerId) {
        return repo.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsBysalon(Long salonId) {
        return repo.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {
        Booking booking = repo.findById(id).orElse(null);
        if (booking == null) {
            throw new Exception("Booking not Found");
        }
        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {
        Booking booking = getBookingById(bookingId);
        booking.setStatus(status);

        return repo.save(booking);
    }

    @Override
    public Boolean cancelBooking(Long bookingId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelBooking'");
    }

    @Override
    public List<Booking> getBookingByDate(LocalDate date, Long SalonId) {
        List<Booking> allBookings = getBookingsBysalon(SalonId);

        if (date == null) {
            return allBookings;
        }

        allBookings.stream().filter(booking -> isSameDate(booking.getStartTime(), date) ||
                isSameDate(booking.getEndTime(), date))
                .collect(Collectors.toList());
        throw new UnsupportedOperationException("Unimplemented method 'getBookingByDate'");
    }

    private Boolean isSameDate(LocalDateTime dateTime, LocalDate date) {
        return dateTime.toLocalDate().isEqual(date);

    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
       List<Booking> bookings = getBookingsBysalon(salonId);
       
       int totalEarnings=bookings.stream().mapToInt(Booking::getTotalPrice).sum();

       Integer totalBooking = bookings.size();

       List<Booking> cancelledBookings =bookings.stream().filter(booking-> booking.getStatus()
       .equals(BookingStatus.CANCEL)).collect(Collectors.toList());


       Double totalRefund = cancelledBookings.stream().mapToDouble(Booking::getTotalPrice).sum();


       SalonReport salonReport = new SalonReport();
       salonReport.setSalonId(salonId);
       salonReport.setCancelledBookings(cancelledBookings.size());
       salonReport.setTotalBooking(totalBooking);
       salonReport.setTotalEarnings(totalEarnings);
       salonReport.setTotalRefund(totalRefund);
       return salonReport;
    }

}
