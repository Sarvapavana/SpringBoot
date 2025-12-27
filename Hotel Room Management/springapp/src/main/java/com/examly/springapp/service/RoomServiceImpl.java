package com.examly.springapp.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService{
    @Autowired
    RoomRepo roomRepo;

    @Autowired
    RoomCategoryRepo roomCategoryRepo;

    @Override
    public Room addRoom(Room room) {
        Long categoryId=room.getRoomCategory().getCategoryId();
        RoomCategory category = roomCategoryRepo.findById(categoryId).orElse(null);
        if(category==null){
            throw new RuntimeException("RoomCategory not found");
        }
        room.setRoomCategory(category);
        return roomRepo.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    @Override
    public Room getRoomById(Long roomId) {
        return roomRepo.findById(roomId).orElse(null);
    }

    @Override
    public Room updateRoom(Long roomId, Room room) {
        if(roomRepo.existsById(roomId)){
            Room toupdateroom=roomRepo.findById(roomId).orElse(null);
            toupdateroom.setAvailable(room.isAvailable());
            toupdateroom.setPricePerNight(room.getPricePerNight());
            toupdateroom.setRoomId(room.getRoomId());
            toupdateroom.setRoomNumber(room.getRoomNumber());
            return toupdateroom;
        }
        return null;
    }

    @Override
    public Room getRoomByNumber(String roomNumber){
        return roomRepo.findByRoomNumber(roomNumber).orElseThrow(()-> new RuntimeException("No room found with number: "+roomNumber));
    }

    @Override
    public List<Room> getRoomsByCategoryName(String categoryName){
        return roomRepo.findByRoomCategory_CategoryName(categoryName);
    }
    
}