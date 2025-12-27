package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    @Autowired
    RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(@RequestBody(required=false) RoomCategory roomCategory){
        if(roomCategory==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        RoomCategory savedObject=roomCategoryService.addRoomCategory(roomCategory);
        return new ResponseEntity<>(savedObject,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories(){
        List<RoomCategory> category=roomCategoryService.getAllRoomCategories();
        if(category==null||category.isEmpty()){
            return new ResponseEntity<> (HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(category,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id){
        try{
            RoomCategory catId=roomCategoryService.getRoomCategoryById(id);
            return new ResponseEntity<> (catId, HttpStatus.OK);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateRoomCategory(@RequestBody RoomCategory categories){
        RoomCategory updated=roomCategoryService.updateRoomCategory(categories);
        
        return new ResponseEntity<> (updated,HttpStatus.OK);
    }

    @GetMapping("/page/{pageNumber}/{pagesize}")
    public ResponseEntity<Page<RoomCategory>> getCategoriesWithPagination(@PathVariable int pageNumber,@PathVariable int pagesize){
        Page<RoomCategory> pages=roomCategoryService.getCategoriesWithPagination(pageNumber,pagesize);
        return new ResponseEntity<> (pages, HttpStatus.OK);
        
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        roomCategoryService.deletCategory(id);
        return new ResponseEntity<> (HttpStatus.NO_CONTENT);
    }

}
