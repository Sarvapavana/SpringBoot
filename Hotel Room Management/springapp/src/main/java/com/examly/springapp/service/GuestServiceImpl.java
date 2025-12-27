package com.examly.springapp.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService{
    @Autowired
    GuestRepo guestRepo;

    @Override
    public Guest addGuest(Guest guest) {
        return guestRepo.save(guest);
    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }

    @Override
    public Guest getGuestById(Long guestId) {
        return guestRepo.findById(guestId).orElseThrow(()->new RuntimeException("Guest not found"));
    }

    @Override
    public Guest updateGuest(Long guestId,Guest guestdetails) {
        Guest guest=guestRepo.findById(guestId).orElseThrow(()-> new RuntimeException("Guest not found "));
        guest.setName(guestdetails.getName());
        guest.setPhone(guestdetails.getPhone());
        guest.setEmail(guestdetails.getEmail());
        return guestRepo.save(guest);
    }

    @Override
    public List<Guest> getGuestByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }

    @Override
    public List<Guest> getGuestByEmail(String email){
        return guestRepo.findByEmail(email);
    }
}
