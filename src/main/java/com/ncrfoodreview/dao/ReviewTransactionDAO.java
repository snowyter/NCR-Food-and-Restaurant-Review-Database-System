package com.ncrfoodreview.dao;

import com.ncrfoodreview.model.ReviewTransaction;
import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// ReviewTransactionDAO handles all database operations related to REVIEW_TRANSACTION table
public class ReviewTransactionDAO {

    // Method to add a new review to the database
    public boolean addReview(ReviewTransaction review) {
        // SQL query to insert a new review
        String sql = "INSERT INTO REVIEW_TRANSACTION (review_id, user_id, restaurant_id, staff_rating, food_rating, review_date) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set all parameters for the prepared statement
            pstmt.setString(1, review.getReviewId());           // Set review_id
            pstmt.setString(2, review.getUserId());             // Set user_id (foreign key)
            pstmt.setString(3, review.getRestaurantId());       // Set restaurant_id (foreign key)
            pstmt.setInt(4, review.getStaffRating());           // Set staff_rating
            pstmt.setInt(5, review.getFoodRating());            // Set food_rating
            pstmt.setObject(6, review.getReviewDate());         // Set review_date using setObject

            // Execute the insert query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if insert was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to update an existing review
    public boolean updateReview(ReviewTransaction review) {
        // SQL query to update a review
        String sql = "UPDATE REVIEW_TRANSACTION SET user_id = ?, restaurant_id = ?, staff_rating = ?, food_rating = ?, review_date = ? WHERE review_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set all parameters for the prepared statement
            pstmt.setString(1, review.getUserId());             // Set user_id
            pstmt.setString(2, review.getRestaurantId());       // Set restaurant_id
            pstmt.setInt(3, review.getStaffRating());           // Set staff_rating
            pstmt.setInt(4, review.getFoodRating());            // Set food_rating
            pstmt.setObject(5, review.getReviewDate());         // Set review_date using setObject
            pstmt.setString(6, review.getReviewId());           // Set review_id in WHERE clause

            // Execute the update query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if update was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to delete a review by its ID
    public boolean deleteReview(String reviewId) {
        // SQL query to delete a review
        String sql = "DELETE FROM REVIEW_TRANSACTION WHERE review_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, reviewId);  // Set review_id in WHERE clause

            // Execute the delete query
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;  // Return true if delete was successful

        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
            return false;
        }
    }

    // Method to retrieve all reviews for a specific restaurant
    public List<ReviewTransaction> getReviewsByRestaurant(String restaurantId) {
        // Create a list to store reviews
        List<ReviewTransaction> reviews = new ArrayList<>();
        
        // SQL query to retrieve all reviews for a restaurant
        String sql = "SELECT * FROM REVIEW_TRANSACTION WHERE restaurant_id = ? ORDER BY review_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, restaurantId);  // Set restaurant_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new ReviewTransaction object and populate it with data
                    ReviewTransaction review = new ReviewTransaction(
                            rs.getString("review_id"),           // Get review_id
                            rs.getString("user_id"),             // Get user_id
                            rs.getString("restaurant_id"),       // Get restaurant_id
                            rs.getInt("staff_rating"),           // Get staff_rating
                            rs.getInt("food_rating"),            // Get food_rating
                            rs.getObject("review_date", java.sql.Timestamp.class)       // Get review_date using getObject
                    );
                    // Add the review to the list
                    reviews.add(review);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of reviews
        return reviews;
    }

    // Method to retrieve all reviews by a specific user
    public List<ReviewTransaction> getReviewsByUser(String userId) {
        // Create a list to store reviews
        List<ReviewTransaction> reviews = new ArrayList<>();
        
        // SQL query to retrieve all reviews by a user
        String sql = "SELECT * FROM REVIEW_TRANSACTION WHERE user_id = ? ORDER BY review_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, userId);  // Set user_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Iterate through each row in the result set
                while (rs.next()) {
                    // Create a new ReviewTransaction object and populate it with data
                    ReviewTransaction review = new ReviewTransaction(
                            rs.getString("review_id"),           // Get review_id
                            rs.getString("user_id"),             // Get user_id
                            rs.getString("restaurant_id"),       // Get restaurant_id
                            rs.getInt("staff_rating"),           // Get staff_rating
                            rs.getInt("food_rating"),            // Get food_rating
                            rs.getObject("review_date", java.sql.Timestamp.class)       // Get review_date using getObject
                    );
                    // Add the review to the list
                    reviews.add(review);
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return the list of reviews
        return reviews;
    }

    // Method to retrieve a specific review by its ID
    public ReviewTransaction getReviewById(String reviewId) {
        // SQL query to retrieve a review by its ID
        String sql = "SELECT * FROM REVIEW_TRANSACTION WHERE review_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, reviewId);  // Set review_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Check if a result was found
                if (rs.next()) {
                    // Create and return a new ReviewTransaction object populated with the result
                    return new ReviewTransaction(
                            rs.getString("review_id"),           // Get review_id
                            rs.getString("user_id"),             // Get user_id
                            rs.getString("restaurant_id"),       // Get restaurant_id
                            rs.getInt("staff_rating"),           // Get staff_rating
                            rs.getInt("food_rating"),            // Get food_rating
                            rs.getObject("review_date", java.sql.Timestamp.class)       // Get review_date using getObject
                    );
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return null if no review was found
        return null;
    }

    // Method to calculate the average rating for a restaurant
    public double getAverageRatingForRestaurant(String restaurantId) {
        // SQL query to calculate the average of staff and food ratings
        String sql = "SELECT AVG((staff_rating + food_rating) / 2.0) AS avg_rating FROM REVIEW_TRANSACTION WHERE restaurant_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, restaurantId);  // Set restaurant_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Check if a result was found
                if (rs.next()) {
                    // Return the average rating, or 0 if no reviews exist
                    double avgRating = rs.getDouble("avg_rating");
                    // Check if the value is NULL (no reviews)
                    if (rs.wasNull()) {
                        return 0.0;
                    }
                    return avgRating;
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return 0 if calculation fails
        return 0.0;
    }

    // Method to get the count of reviews for a restaurant
    public int getReviewCountForRestaurant(String restaurantId) {
        // SQL query to count reviews for a restaurant
        String sql = "SELECT COUNT(*) AS review_count FROM REVIEW_TRANSACTION WHERE restaurant_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Set the parameter for the prepared statement
            pstmt.setString(1, restaurantId);  // Set restaurant_id in WHERE clause

            // Execute the select query
            try (ResultSet rs = pstmt.executeQuery()) {
                // Check if a result was found
                if (rs.next()) {
                    // Return the count of reviews
                    return rs.getInt("review_count");
                }
            }
        } catch (SQLException e) {
            // Print error details for debugging
            e.printStackTrace();
        }
        
        // Return 0 if count fails
        return 0;
    }
}