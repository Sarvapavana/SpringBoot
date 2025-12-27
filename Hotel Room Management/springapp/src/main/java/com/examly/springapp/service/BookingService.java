package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Booking;

public interface BookingService {
    public Booking addBooking(Booking booking);

    public List<Booking> getBookings();

    public Booking getBookingById(Long bookingId);
}
