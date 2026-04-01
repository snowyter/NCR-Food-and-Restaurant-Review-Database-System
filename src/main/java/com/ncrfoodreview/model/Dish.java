package com.ncrfoodreview.model;

// Dish model class represents a menu item in a restaurant
public class Dish {
    private String dishId;              // Unique identifier for the dish
    private String restaurantId;        // Foreign key reference to RESTAURANT table
    private String typeId;              // Foreign key reference to DISH_TYPE table
    private String dishName;            // Name of the dish
    private double price;               // Price of the dish
    private String preparationTime;     // Time required to prepare the dish
    private boolean isVegan;            // Flag indicating if the dish is vegan
    private boolean isVegetarian;       // Flag indicating if the dish is vegetarian

    // Default constructor with no parameters
    public Dish() {
    }

    // Parameterized constructor that initializes all fields
    public Dish(String dishId, String restaurantId, String typeId, String dishName, 
                double price, String preparationTime, boolean isVegan, boolean isVegetarian) {
        this.dishId = dishId;
        this.restaurantId = restaurantId;
        this.typeId = typeId;
        this.dishName = dishName;
        this.price = price;
        this.preparationTime = preparationTime;
        this.isVegan = isVegan;
        this.isVegetarian = isVegetarian;
    }

    // Getter for dishId
    public String getDishId() {
        return dishId;
    }

    // Setter for dishId
    public void setDishId(String dishId) {
        this.dishId = dishId;
    }

    // Getter for restaurantId
    public String getRestaurantId() {
        return restaurantId;
    }

    // Setter for restaurantId
    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    // Getter for typeId
    public String getTypeId() {
        return typeId;
    }

    // Setter for typeId
    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    // Getter for dishName
    public String getDishName() {
        return dishName;
    }

    // Setter for dishName
    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for preparationTime
    public String getPreparationTime() {
        return preparationTime;
    }

    // Setter for preparationTime
    public void setPreparationTime(String preparationTime) {
        this.preparationTime = preparationTime;
    }

    // Getter for isVegan
    public boolean isVegan() {
        return isVegan;
    }

    // Setter for isVegan
    public void setVegan(boolean isVegan) {
        this.isVegan = isVegan;
    }

    // Getter for isVegetarian
    public boolean isVegetarian() {
        return isVegetarian;
    }

    // Setter for isVegetarian
    public void setVegetarian(boolean isVegetarian) {
        this.isVegetarian = isVegetarian;
    }
}