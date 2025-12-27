package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {
    public RoomCategory addRoomCategory(RoomCategory roomCategory);

    public List<RoomCategory> getAllRoomCategories();
    
    public RoomCategory getRoomCategoryById(Long categoryId);

    public RoomCategory updateRoomCategory(RoomCategory categories);

    public void deletCategory(Long categoryId);

    Page<RoomCategory> getCategoriesWithPagination(int page,int size);
}
