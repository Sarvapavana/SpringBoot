package com.examly.springapp.service;

import java.util.List;


import com.examly.springapp.model.Room;

public interface RoomService {

    public Room addRoom(Room room);

    public List<Room> getAllRooms();

    public Room getRoomById(Long roomId);

    public Room updateRoom(Long roomId,Room room);

    public Room getRoomByNumber(String roomNumber);

    List<Room> getRoomsByCategoryName(String categoryName);
}
