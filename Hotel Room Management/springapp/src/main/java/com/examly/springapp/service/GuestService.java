package com.examly.springapp.service;

import java.util.List;


import com.examly.springapp.model.Guest;

public interface GuestService {
    public Guest addGuest(Guest guest);
    public List<Guest> getAllGuests();
    public Guest getGuestById(Long guestId);
    public Guest updateGuest(Long guestId, Guest guestdetails);
    public List<Guest> getGuestByPhone(String phone);
    public List<Guest> getGuestByEmail(String email);
}