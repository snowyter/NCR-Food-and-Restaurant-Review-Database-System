package com.ncrfoodreview.dao;

import com.ncrfoodreview.model.Restaurant;
import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAO {

    public boolean addRestaurant(Restaurant restaurant) {
        String sql = "INSERT INTO RESTAURANT (restaurant_id, name, cuisine, location, Price_range) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, restaurant.getRestaurantId());
            pstmt.setString(2, restaurant.getName());
            pstmt.setString(3, restaurant.getCuisine());
            pstmt.setString(4, restaurant.getLocation());
            pstmt.setString(5, restaurant.getPriceRange());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateRestaurant(Restaurant restaurant) {
        String sql = "UPDATE RESTAURANT SET name = ?, cuisine = ?, location = ?, Price_range = ? WHERE restaurant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisine());
            pstmt.setString(3, restaurant.getLocation());
            pstmt.setString(4, restaurant.getPriceRange());
            pstmt.setString(5, restaurant.getRestaurantId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteRestaurant(String restaurantId) {
        String sql = "DELETE FROM RESTAURANT WHERE restaurant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, restaurantId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM RESTAURANT WHERE cuisine = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cuisine);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Restaurant restaurant = new Restaurant(
                            rs.getString("restaurant_id"),
                            rs.getString("name"),
                            rs.getString("cuisine"),
                            rs.getString("location"),
                            rs.getString("Price_range")
                    );
                    restaurants.add(restaurant);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
}
