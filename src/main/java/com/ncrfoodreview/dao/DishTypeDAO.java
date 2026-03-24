package com.ncrfoodreview.dao;

import com.ncrfoodreview.model.DishType;
import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// DishTypeDAO handles all database operations related to DISH_TYPE table
public class DishTypeDAO {

    // Method to add a new dish type to the database
    public boolean addDishType(DishType dishType) {
        // SQL query to insert a new dish type
        String sql = "INSERT INTO DISH_TYPE (type_id, type_name) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameters for the prepared statement
            pstmt.setString(1, dishType.getTypeId());      // Set type_id
            pstmt.setString(2, dishType.getTypeName());    // Set type_name

            // Execute the insert query and check if it was successful
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if at least one row was inserted

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to update an existing dish type
    public boolean updateDishType(DishType dishType) {
        // SQL query to update a dish type
        String sql = "UPDATE DISH_TYPE SET type_name = ? WHERE type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameters for the prepared statement
            pstmt.setString(1, dishType.getTypeName());    // Set type_name
            pstmt.setString(2, dishType.getTypeId());      // Set type_id in WHERE clause

            // Execute the update query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if at least one row was updated

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to delete a dish type by its ID
    public boolean deleteDishType(String typeId) {
        // SQL query to delete a dish type
        String sql = "DELETE FROM DISH_TYPE WHERE type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, typeId);  // Set type_id in WHERE clause

            // Execute the delete query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if at least one row was deleted

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to retrieve all dish types from the database
    public List<DishType> getAllDishTypes() {
        // Create a list to store all dish types
        List<DishType> dishTypes = new ArrayList<>();
        
        // SQL query to retrieve all dish types
        String sql = "SELECT * FROM DISH_TYPE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Execute the select query and get the result set
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new DishType object and populate it with data from the result set
                    DishType dishType = new DishType(
                            rs.getString("type_id"),      // Get type_id from result set
                            rs.getString("type_name")     // Get type_name from result set
                    );
                    // Add the dish type to the list
                    dishTypes.add(dishType);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of dish types
        return dishTypes;
    }

    // Method to retrieve a specific dish type by its ID
    public DishType getDishTypeById(String typeId) {
        // SQL query to retrieve a dish type by its ID
        String sql = "SELECT * FROM DISH_TYPE WHERE type_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, typeId);  // Set type_id in WHERE clause

            // Execute the select query and get the result set
            try (ResultSet rs = pstmt.executeQuery()) {
                // Check if a result was found
                if (rs.next()) {
                    // Create and return a new DishType object populated with the result
                    return new DishType(
                            rs.getString("type_id"),      // Get type_id from result set
                            rs.getString("type_name")     // Get type_name from result set
                    );
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return null if no dish type was found
        return null;
    }
}