package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;

@Service
public class BookingServiceImpl implements BookingService{
    
    @Autowired
    BookingRepo bookingRepo;

    @Override
    public Booking addBooking(Booking booking){
        return bookingRepo.save(booking);
    }

    @Override
    public List<Booking> getBookings(){
        return bookingRepo.findAll();
    }

    @Override
    public Booking getBookingById(Long bookingId){
        return bookingRepo.findById(bookingId).orElse(null);
    }
}
