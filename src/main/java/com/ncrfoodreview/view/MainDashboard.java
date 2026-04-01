package com.ncrfoodreview.view;

import javax.swing.*;
import java.awt.*;

// MainDashboard is the main menu screen of the application
public class MainDashboard extends JFrame {

    // Constructor that sets up the main dashboard GUI
    public MainDashboard() {
        // Set window properties
        setTitle("NCR Food and Restaurant Review Database System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel with 6 rows and 1 column for buttons, with spacing
        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Create buttons for each major function
        JButton btnManageRestaurants = new JButton("Manage Restaurants");
        JButton btnManageDishes = new JButton("Manage Dishes");
        JButton btnBookmarkRestaurant = new JButton("Bookmark a Restaurant");
        JButton btnReviews = new JButton("Manage Reviews");
        JButton btnExit = new JButton("Exit");

        // Add action listeners to open respective windows
        btnManageRestaurants.addActionListener(e -> new ManageRestaurantWindow().setVisible(true));
        btnManageDishes.addActionListener(e -> new DishWindow().setVisible(true));
        btnBookmarkRestaurant.addActionListener(e -> new BookmarkWindow().setVisible(true));
        btnReviews.addActionListener(e -> new ReviewWindow().setVisible(true));
        btnExit.addActionListener(e -> System.exit(0));

        // Add all buttons to the panel
        panel.add(btnManageRestaurants);
        panel.add(btnManageDishes);
        panel.add(btnBookmarkRestaurant);
        panel.add(btnReviews);
        panel.add(btnExit);

        // Add the panel to the frame
        add(panel);
        
        // Center the window on the screen
        setLocationRelativeTo(null);
    }
}