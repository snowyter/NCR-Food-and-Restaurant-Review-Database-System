package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.DishTypeDAO;
import com.ncrfoodreview.model.DishType;

import java.util.List;

// DishTypeController handles business logic for dish type operations
public class DishTypeController {
    private DishTypeDAO dishTypeDAO;  // DAO object for database operations

    // Constructor that initializes the DishTypeDAO
    public DishTypeController() {
        this.dishTypeDAO = new DishTypeDAO();
    }

    // Method to add a new dish type
    public boolean addDishType(DishType dishType) {
        return dishTypeDAO.addDishType(dishType);
    }

    // Method to update an existing dish type
    public boolean updateDishType(DishType dishType) {
        return dishTypeDAO.updateDishType(dishType);
    }

    // Method to delete a dish type by its ID
    public boolean deleteDishType(String typeId) {
        return dishTypeDAO.deleteDishType(typeId);
    }

    // Method to retrieve all dish types
    public List<DishType> getAllDishTypes() {
        return dishTypeDAO.getAllDishTypes();
    }

    // Method to retrieve a specific dish type by ID
    public DishType getDishTypeById(String typeId) {
        return dishTypeDAO.getDishTypeById(typeId);
    }
}