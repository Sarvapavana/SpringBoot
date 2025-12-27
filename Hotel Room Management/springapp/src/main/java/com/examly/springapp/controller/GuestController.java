package com.examly.springapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    @Autowired
    GuestService guestService;

    @PostMapping
    public ResponseEntity<Guest> createGuest(@RequestBody Guest guest){
        Guest savedObject=guestService.addGuest(guest);
        return new ResponseEntity<> (savedObject, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Guest>> getAllGuests(){
        List<Guest> guests=guestService.getAllGuests();
        return new ResponseEntity<>(guests, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guest> getGuestById(@PathVariable Long id){
        Guest guest=guestService.getGuestById(id);
        return new ResponseEntity<> (guest,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> updateGuest(@PathVariable Long id, @RequestBody Guest guestdetails){
        Guest updated =guestService.updateGuest(id,guestdetails);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone){
        List<Guest> data=guestService.getGuestByPhone(phone);
        if(data.isEmpty()){
            return new ResponseEntity<> ("No guest found with phone: "+phone, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<> (data, HttpStatus.OK); 
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> getByEmail(@PathVariable String email){
        List<Guest> guestemail=guestService.getGuestByEmail(email);
        return new ResponseEntity<> (guestemail, HttpStatus.OK);
    }
    
}