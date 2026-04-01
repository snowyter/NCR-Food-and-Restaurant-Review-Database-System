package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.ReviewTransactionDAO;
import com.ncrfoodreview.model.ReviewTransaction;

import java.util.List;

// ReviewController handles business logic for review operations
public class ReviewController {
    private ReviewTransactionDAO reviewDAO;  // DAO object for database operations

    // Constructor that initializes the ReviewTransactionDAO
    public ReviewController() {
        this.reviewDAO = new ReviewTransactionDAO();
    }

    // Method to add a new review
    public boolean addReview(ReviewTransaction review) {
        return reviewDAO.addReview(review);
    }

    // Method to update an existing review
    public boolean updateReview(ReviewTransaction review) {
        return reviewDAO.updateReview(review);
    }

    // Method to delete a review by its ID
    public boolean deleteReview(String reviewId) {
        return reviewDAO.deleteReview(reviewId);
    }

    // Method to retrieve all reviews for a restaurant
    public List<ReviewTransaction> getReviewsByRestaurant(String restaurantId) {
        return reviewDAO.getReviewsByRestaurant(restaurantId);
    }

    // Method to retrieve all reviews by a specific user
    public List<ReviewTransaction> getReviewsByUser(String userId) {
        return reviewDAO.getReviewsByUser(userId);
    }

    // Method to retrieve a specific review by ID
    public ReviewTransaction getReviewById(String reviewId) {
        return reviewDAO.getReviewById(reviewId);
    }

    // Method to get the average rating for a restaurant
    public double getAverageRatingForRestaurant(String restaurantId) {
        return reviewDAO.getAverageRatingForRestaurant(restaurantId);
    }

    // Method to get the review count for a restaurant
    public int getReviewCountForRestaurant(String restaurantId) {
        return reviewDAO.getReviewCountForRestaurant(restaurantId);
    }
}