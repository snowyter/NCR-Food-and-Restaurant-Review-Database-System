package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.DishDAO;
import com.ncrfoodreview.model.Dish;

import java.util.List;

// DishController handles business logic for dish operations
public class DishController {
    private DishDAO dishDAO;  // DAO object for database operations

    // Constructor that initializes the DishDAO
    public DishController() {
        this.dishDAO = new DishDAO();
    }

    // Method to add a new dish
    public boolean addDish(Dish dish) {
        return dishDAO.addDish(dish);
    }

    // Method to update an existing dish
    public boolean updateDish(Dish dish) {
        return dishDAO.updateDish(dish);
    }

    // Method to delete a dish by its ID
    public boolean deleteDish(String dishId) {
        return dishDAO.deleteDish(dishId);
    }

    // Method to retrieve all dishes for a restaurant
    public List<Dish> getDishesByRestaurant(String restaurantId) {
        return dishDAO.getDishesByRestaurant(restaurantId);
    }

    // Method to retrieve all dishes of a specific type
    public List<Dish> getDishesByType(String typeId) {
        return dishDAO.getDishesByType(typeId);
    }

    // Method to retrieve a specific dish by ID
    public Dish getDishById(String dishId) {
        return dishDAO.getDishById(dishId);
    }

    // Method to retrieve all vegan dishes
    public List<Dish> getAllVeganDishes() {
        return dishDAO.getAllVeganDishes();
    }

    // Method to retrieve all vegetarian dishes
    public List<Dish> getAllVegetarianDishes() {
        return dishDAO.getAllVegetarianDishes();
    }
}