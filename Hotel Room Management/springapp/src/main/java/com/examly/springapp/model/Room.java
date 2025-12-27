package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Room {
    @Id
    @GeneratedValue
    private Long roomId;
    private String roomNumber;
    @JsonFormat(shape = JsonFormat.Shape.NUMBER_INT)
    private double pricePerNight;
    private boolean available;
    @ManyToOne
    @JoinColumn(name="category_id")
    private RoomCategory roomCategory;
    public Long getRoomId() {
        return roomId;
    }
    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
    public String getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public RoomCategory getRoomCategory() {
        return roomCategory;
    }
    public void setRoomCategory(RoomCategory roomCategory) {
        this.roomCategory = roomCategory;
    }
    public Room() {
    }
    public Room(Long roomId, String roomNumber, double pricePerNight, boolean available, RoomCategory roomCategory) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.available = available;
        this.roomCategory = roomCategory;
    }
    
    
}
