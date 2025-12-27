package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService{
    @Autowired
    RoomCategoryRepo roomCategoryRepo;


    @Override
    public RoomCategory addRoomCategory(RoomCategory roomCategory) {
        return roomCategoryRepo.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return roomCategoryRepo.findAll();
    }

    @Override
    public RoomCategory getRoomCategoryById(Long categoryId) {
        return roomCategoryRepo.findById(categoryId).orElseThrow(()-> new RuntimeException("Room category not found with id: "+categoryId));
    }

    @Override
    public RoomCategory updateRoomCategory(RoomCategory categories) {
        return roomCategoryRepo.save(categories);
    }

    @Override
    public void deletCategory(Long categoryId) {
        roomCategoryRepo.deleteById(categoryId);
    }
    
    @Override
    public Page<RoomCategory> getCategoriesWithPagination(int page,int size){
        Pageable pageable=PageRequest.of(page, size, Sort.by("categoryId").ascending());
        return roomCategoryRepo.findAll(pageable);
    }
}
