package com.ncrfoodreview.model;

import java.sql.Timestamp;

// ReviewTransaction model class represents a user's review of a restaurant
public class ReviewTransaction {
    private String reviewId;        // Unique identifier for the review
    private String userId;          // Foreign key reference to USER table
    private String restaurantId;    // Foreign key reference to RESTAURANT table
    private int staffRating;        // Rating for staff (1-5)
    private int foodRating;         // Rating for food (1-5)
    private Timestamp reviewDate;   // Date and time when the review was created

    // Default constructor with no parameters
    public ReviewTransaction() {
    }

    // Parameterized constructor that initializes all fields
    public ReviewTransaction(String reviewId, String userId, String restaurantId, 
                           int staffRating, int foodRating, Timestamp reviewDate) {
        this.reviewId = reviewId;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.staffRating = staffRating;
        this.foodRating = foodRating;
        this.reviewDate = reviewDate;
    }

    // Getter for reviewId
    public String getReviewId() {
        return reviewId;
    }

    // Setter for reviewId
    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    // Getter for userId
    public String getUserId() {
        return userId;
    }

    // Setter for userId
    public void setUserId(String userId) {
        this.userId = userId;
    }

    // Getter for restaurantId
    public String getRestaurantId() {
        return restaurantId;
    }

    // Setter for restaurantId
    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    // Getter for staffRating
    public int getStaffRating() {
        return staffRating;
    }

    // Setter for staffRating with validation (1-5)
    public void setStaffRating(int staffRating) {
        if (staffRating >= 1 && staffRating <= 5) {
            this.staffRating = staffRating;
        }
    }

    // Getter for foodRating
    public int getFoodRating() {
        return foodRating;
    }

    // Setter for foodRating with validation (1-5)
    public void setFoodRating(int foodRating) {
        if (foodRating >= 1 && foodRating <= 5) {
            this.foodRating = foodRating;
        }
    }

    // Getter for reviewDate
    public Timestamp getReviewDate() {
        return reviewDate;
    }

    // Setter for reviewDate
    public void setReviewDate(Timestamp reviewDate) {
        this.reviewDate = reviewDate;
    }

    // Method to calculate the average rating of staff and food
    public double getAverageRating() {
        return (staffRating + foodRating) / 2.0;
    }
}