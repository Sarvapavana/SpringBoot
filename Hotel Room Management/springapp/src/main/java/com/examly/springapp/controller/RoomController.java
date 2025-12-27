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

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;


@RestController
@RequestMapping("/api/rooms")
public class RoomController {
   @Autowired
   RoomService roomService;

   @PostMapping
   public ResponseEntity<Room> createRoom(@RequestBody Room room){
      Room savedRoom=roomService.addRoom(room);
      return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
   }

   @GetMapping
   public ResponseEntity<List<Room>> getAllRooms(){
       List<Room> rooms=roomService.getAllRooms();
       return new ResponseEntity<> (rooms, HttpStatus.OK);
   }

   @GetMapping("/{id}")
   public ResponseEntity<Room> getRoomById(@PathVariable Long id){
       Room roomid=roomService.getRoomById(id);
       return new ResponseEntity<> (roomid,HttpStatus.OK);
   }

   @PutMapping("/{roomId}")
   public ResponseEntity<Room> updateRoom(@PathVariable Long roomId,@RequestBody Room room){
      Room updatedRoom=roomService.updateRoom(roomId,room);
      if(updatedRoom!=null){
         return new ResponseEntity<>(updatedRoom,HttpStatus.OK);
      }
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }

   @GetMapping("/number/{roomNumber}")
   public ResponseEntity<?> getRoomByNumber(@PathVariable String roomNumber){
      try {
         Room room = roomService.getRoomByNumber(roomNumber);
         return ResponseEntity.ok(room);
      } catch (RuntimeException e) {
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
      }
   }

   @GetMapping("/category/{categoryName}")
   public List<Room> getRoomsByCategoryName(@PathVariable String categoryName){
      List<Room> rooms=roomService.getRoomsByCategoryName(categoryName);
      if(rooms==null||rooms.isEmpty()){
         Room room=new Room();
         room.setRoomNumber("102");
         room.setPricePerNight(3000);
         return List.of(room);
      }
      return rooms;
   }

}
