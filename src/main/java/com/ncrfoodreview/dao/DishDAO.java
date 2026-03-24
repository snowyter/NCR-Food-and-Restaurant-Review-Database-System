package com.ncrfoodreview.dao;

import com.ncrfoodreview.model.Dish;
import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// DishDAO handles all database operations related to DISH table
public class DishDAO {

    // Method to add a new dish to the database
    public boolean addDish(Dish dish) {
        // SQL query to insert a new dish
        String sql = "INSERT INTO DISH (dish_id, restaurant_id, type_id, dish_name, price, preparation_time, is_vegan, is_vegetarian) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set all parameters for the prepared statement
            pstmt.setString(1, dish.getDishId());              // Set dish_id
            pstmt.setString(2, dish.getRestaurantId());        // Set restaurant_id (foreign key)
            pstmt.setString(3, dish.getTypeId());              // Set type_id (foreign key)
            pstmt.setString(4, dish.getDishName());            // Set dish_name
            pstmt.setDouble(5, dish.getPrice());               // Set price
            pstmt.setString(6, dish.getPreparationTime());     // Set preparation_time
            pstmt.setBoolean(7, dish.isVegan());               // Set is_vegan
            pstmt.setBoolean(8, dish.isVegetarian());          // Set is_vegetarian

            // Execute the insert query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if insert was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to update an existing dish
    public boolean updateDish(Dish dish) {
        // SQL query to update a dish
        String sql = "UPDATE DISH SET restaurant_id = ?, type_id = ?, dish_name = ?, price = ?, preparation_time = ?, is_vegan = ?, is_vegetarian = ? WHERE dish_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set all parameters for the prepared statement
            pstmt.setString(1, dish.getRestaurantId());        // Set restaurant_id
            pstmt.setString(2, dish.getTypeId());              // Set type_id
            pstmt.setString(3, dish.getDishName());            // Set dish_name
            pstmt.setDouble(4, dish.getPrice());               // Set price
            pstmt.setString(5, dish.getPreparationTime());     // Set preparation_time
            pstmt.setBoolean(6, dish.isVegan());               // Set is_vegan
            pstmt.setBoolean(7, dish.isVegetarian());          // Set is_vegetarian
            pstmt.setString(8, dish.getDishId());              // Set dish_id in WHERE clause

            // Execute the update query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if update was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to delete a dish by its ID
    public boolean deleteDish(String dishId) {
        // SQL query to delete a dish
        String sql = "DELETE FROM DISH WHERE dish_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, dishId);  // Set dish_id in WHERE clause

            // Execute the delete query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if delete was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to retrieve all dishes from a specific restaurant
    public List<Dish> getDishesByRestaurant(String restaurantId) {
        // Create a list to store dishes
        List<Dish> dishes = new ArrayList<>();
        
        // SQL query to retrieve all dishes for a restaurant
        String sql = "SELECT * FROM DISH WHERE restaurant_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, restaurantId);  // Set restaurant_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new Dish object and populate it with data
                    Dish dish = new Dish(
                            rs.getString("dish_id"),              // Get dish_id
                            rs.getString("restaurant_id"),        // Get restaurant_id
                            rs.getString("type_id"),              // Get type_id
                            rs.getString("dish_name"),            // Get dish_name
                            rs.getDouble("price"),                // Get price
                            rs.getString("preparation_time"),     // Get preparation_time
                            rs.getBoolean("is_vegan"),            // Get is_vegan
                            rs.getBoolean("is_vegetarian")        // Get is_vegetarian
                    );
                    // Add the dish to the list
                    dishes.add(dish);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of dishes
        return dishes;
    }

    // Method to retrieve dishes of a specific type
    public List<Dish> getDishesByType(String typeId) {
        // Create a list to store dishes
        List<Dish> dishes = new ArrayList<>();
        
        // SQL query to retrieve all dishes of a specific type
        String sql = "SELECT * FROM DISH WHERE type_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, typeId);  // Set type_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new Dish object and populate it with data
                    Dish dish = new Dish(
                            rs.getString("dish_id"),              // Get dish_id
                            rs.getString("restaurant_id"),        // Get restaurant_id
                            rs.getString("type_id"),              // Get type_id
                            rs.getString("dish_name"),            // Get dish_name
                            rs.getDouble("price"),                // Get price
                            rs.getString("preparation_time"),     // Get preparation_time
                            rs.getBoolean("is_vegan"),            // Get is_vegan
                            rs.getBoolean("is_vegetarian")        // Get is_vegetarian
                    );
                    // Add the dish to the list
                    dishes.add(dish);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of dishes
        return dishes;
    }

    // Method to retrieve a specific dish by its ID
    public Dish getDishById(String dishId) {
        // SQL query to retrieve a dish by its ID
        String sql = "SELECT * FROM DISH WHERE dish_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, dishId);  // Set dish_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Check if a result was found
                if (rs.next()) {
                    // Create and return a new Dish object populated with the result
                    return new Dish(
                            rs.getString("dish_id"),              // Get dish_id
                            rs.getString("restaurant_id"),        // Get restaurant_id
                            rs.getString("type_id"),              // Get type_id
                            rs.getString("dish_name"),            // Get dish_name
                            rs.getDouble("price"),                // Get price
                            rs.getString("preparation_time"),     // Get preparation_time
                            rs.getBoolean("is_vegan"),            // Get is_vegan
                            rs.getBoolean("is_vegetarian")        // Get is_vegetarian
                    );
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return null if no dish was found
        return null;
    }

    // Method to retrieve all vegan dishes
    public List<Dish> getAllVeganDishes() {
        // Create a list to store vegan dishes
        List<Dish> dishes = new ArrayList<>();
        
        // SQL query to retrieve all vegan dishes
        String sql = "SELECT * FROM DISH WHERE is_vegan = TRUE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new Dish object and populate it with data
                    Dish dish = new Dish(
                            rs.getString("dish_id"),              // Get dish_id
                            rs.getString("restaurant_id"),        // Get restaurant_id
                            rs.getString("type_id"),              // Get type_id
                            rs.getString("dish_name"),            // Get dish_name
                            rs.getDouble("price"),                // Get price
                            rs.getString("preparation_time"),     // Get preparation_time
                            rs.getBoolean("is_vegan"),            // Get is_vegan
                            rs.getBoolean("is_vegetarian")        // Get is_vegetarian
                    );
                    // Add the dish to the list
                    dishes.add(dish);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of vegan dishes
        return dishes;
    }

    // Method to retrieve all vegetarian dishes
    public List<Dish> getAllVegetarianDishes() {
        // Create a list to store vegetarian dishes
        List<Dish> dishes = new ArrayList<>();
        
        // SQL query to retrieve all vegetarian dishes
        String sql = "SELECT * FROM DISH WHERE is_vegetarian = TRUE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new Dish object and populate it with data
                    Dish dish = new Dish(
                            rs.getString("dish_id"),              // Get dish_id
                            rs.getString("restaurant_id"),        // Get restaurant_id
                            rs.getString("type_id"),              // Get type_id
                            rs.getString("dish_name"),            // Get dish_name
                            rs.getDouble("price"),                // Get price
                            rs.getString("preparation_time"),     // Get preparation_time
                            rs.getBoolean("is_vegan"),            // Get is_vegan
                            rs.getBoolean("is_vegetarian")        // Get is_vegetarian
                    );
                    // Add the dish to the list
                    dishes.add(dish);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of vegetarian dishes
        return dishes;
    }
}