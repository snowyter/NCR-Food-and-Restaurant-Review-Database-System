package com.ncrfoodreview.view;

import com.ncrfoodreview.controller.ReviewController;
import com.ncrfoodreview.model.ReviewTransaction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;
import java.util.List;

// ReviewWindow provides a GUI for managing reviews (Add, View, Get Average Rating)
public class ReviewWindow extends JFrame {
    private JTextField txtReviewId, txtUserId, txtRestaurantId, txtStaffRating, txtFoodRating;
    private JButton btnAdd, btnView, btnGetAvgRating, btnBack;
    private JTextArea txtDisplay;
    private ReviewController reviewController;  // Controller for review operations

    // Constructor that sets up the GUI components
    public ReviewWindow() {
        // Initialize controller
        reviewController = new ReviewController();
        
        // Set window properties
        setTitle("Manage Reviews");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create input panel for review details
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add labels and text fields for review information
        inputPanel.add(new JLabel("Review ID:"));
        txtReviewId = new JTextField();
        inputPanel.add(txtReviewId);

        inputPanel.add(new JLabel("User ID:"));
        txtUserId = new JTextField();
        inputPanel.add(txtUserId);

        inputPanel.add(new JLabel("Restaurant ID:"));
        txtRestaurantId = new JTextField();
        inputPanel.add(txtRestaurantId);

        inputPanel.add(new JLabel("Staff Rating (1-5):"));
        txtStaffRating = new JTextField();
        inputPanel.add(txtStaffRating);

        inputPanel.add(new JLabel("Food Rating (1-5):"));
        txtFoodRating = new JTextField();
        inputPanel.add(txtFoodRating);

        // Add input panel to the frame
        add(inputPanel, BorderLayout.NORTH);

        // Create display area to show reviews
        txtDisplay = new JTextArea();
        txtDisplay.setEditable(false);
        txtDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(txtDisplay), BorderLayout.CENTER);

        // Create button panel for actions
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add Review");
        btnView = new JButton("View Reviews");
        btnGetAvgRating = new JButton("Get Average Rating");
        btnBack = new JButton("Back");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnGetAvgRating);
        buttonPanel.add(btnBack);

        add(buttonPanel, BorderLayout.SOUTH);

        // Add action listener for Add button
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get data from text fields
                String reviewId = txtReviewId.getText();
                String userId = txtUserId.getText();
                String restaurantId = txtRestaurantId.getText();
                String staffRatingStr = txtStaffRating.getText();
                String foodRatingStr = txtFoodRating.getText();

                // Validate that all required fields are filled
                if (reviewId.isEmpty() || userId.isEmpty() || restaurantId.isEmpty() || 
                    staffRatingStr.isEmpty() || foodRatingStr.isEmpty()) {
                    JOptionPane.showMessageDialog(ReviewWindow.this, "Please fill in all required fields.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    // Parse ratings as integers
                    int staffRating = Integer.parseInt(staffRatingStr);
                    int foodRating = Integer.parseInt(foodRatingStr);

                    // Validate that ratings are between 1 and 5
                    if (staffRating < 1 || staffRating > 5 || foodRating < 1 || foodRating > 5) {
                        JOptionPane.showMessageDialog(ReviewWindow.this, "Ratings must be between 1 and 5.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Create a new ReviewTransaction object with current timestamp
                    Timestamp reviewDate = new Timestamp(System.currentTimeMillis());
                    ReviewTransaction review = new ReviewTransaction(reviewId, userId, restaurantId, 
                                                                     staffRating, foodRating, reviewDate);

                    // Add the review to the database
                    if (reviewController.addReview(review)) {
                        JOptionPane.showMessageDialog(ReviewWindow.this, "Review Added Successfully!");
                        // Clear all input fields
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(ReviewWindow.this, "Failed to Add Review.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    // Show error if ratings are not valid numbers
                    JOptionPane.showMessageDialog(ReviewWindow.this, "Please enter valid numeric ratings.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add action listener for View button
        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the restaurant ID to view reviews for
                String restaurantId = txtRestaurantId.getText();

                // Validate that restaurant ID is provided
                if (restaurantId.isEmpty()) {
                    JOptionPane.showMessageDialog(ReviewWindow.this, "Please enter a Restaurant ID to view reviews.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Retrieve all reviews for the restaurant
                List<ReviewTransaction> reviews = reviewController.getReviewsByRestaurant(restaurantId);

                // Display reviews in the text area
                if (reviews.isEmpty()) {
                    txtDisplay.setText("No reviews found for this restaurant.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("REVIEWS FOR RESTAURANT: ").append(restaurantId).append("\n");
                    sb.append("===============================================\n\n");

                    // Iterate through each review and display its information
                    for (ReviewTransaction review : reviews) {
                        sb.append("Review ID: ").append(review.getReviewId()).append("\n");
                        sb.append("User ID: ").append(review.getUserId()).append("\n");
                        sb.append("Staff Rating: ").append(review.getStaffRating()).append("/5\n");
                        sb.append("Food Rating: ").append(review.getFoodRating()).append("/5\n");
                        sb.append("Average Rating: ").append(String.format("%.1f", review.getAverageRating())).append("/5\n");
                        sb.append("Review Date: ").append(review.getReviewDate()).append("\n");
                        sb.append("-----------------------------------------------\n\n");
                    }

                    txtDisplay.setText(sb.toString());
                }
            }
        });

        // Add action listener for Get Average Rating button
        btnGetAvgRating.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the restaurant ID to calculate average rating for
                String restaurantId = txtRestaurantId.getText();

                // Validate that restaurant ID is provided
                if (restaurantId.isEmpty()) {
                    JOptionPane.showMessageDialog(ReviewWindow.this, "Please enter a Restaurant ID to get average rating.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Get the average rating and review count for the restaurant
                double avgRating = reviewController.getAverageRatingForRestaurant(restaurantId);
                int reviewCount = reviewController.getReviewCountForRestaurant(restaurantId);

                // Display the average rating and review count
                StringBuilder sb = new StringBuilder();
                sb.append("RESTAURANT RATING SUMMARY\n");
                sb.append("===============================================\n\n");
                sb.append("Restaurant ID: ").append(restaurantId).append("\n");
                sb.append("Total Reviews: ").append(reviewCount).append("\n");
                
                if (reviewCount > 0) {
                    sb.append("Average Rating: ").append(String.format("%.2f", avgRating)).append("/5\n");
                } else {
                    sb.append("Average Rating: No reviews yet\n");
                }

                txtDisplay.setText(sb.toString());
            }
        });

        // Add action listener for Back button
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the window
                dispose();
            }
        });

        // Center the window on the screen
        setLocationRelativeTo(null);
    }

    // Helper method to clear all input fields
    private void clearFields() {
        txtReviewId.setText("");
        txtUserId.setText("");
        txtRestaurantId.setText("");
        txtStaffRating.setText("");
        txtFoodRating.setText("");
    }
}