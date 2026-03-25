package com.ncrfoodreview.view;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("NCR Food and Restaurant Review Database System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JButton btnManageRestaurants = new JButton("Manage Restaurants");
        JButton btnManageDishes = new JButton("Manage Dishes");
        JButton btnBookmarkRestaurant = new JButton("Bookmark a Restaurant");
        JButton btnReviews = new JButton("Manage Reviews");
        JButton btnWebsiteTrafficReport = new JButton("Website Traffic Report");
        JButton btnExit = new JButton("Exit");

        btnManageRestaurants.addActionListener(e -> new ManageRestaurantWindow().setVisible(true));
        btnManageDishes.addActionListener(e -> new DishWindow().setVisible(true));
        btnBookmarkRestaurant.addActionListener(e -> new BookmarkWindow().setVisible(true));
        btnReviews.addActionListener(e -> new ReviewWindow().setVisible(true));
        btnWebsiteTrafficReport.addActionListener(e -> new ReportWindow().setVisible(true));
        btnExit.addActionListener(e -> System.exit(0));

        panel.add(btnManageRestaurants);
        panel.add(btnManageDishes);
        panel.add(btnBookmarkRestaurant);
        panel.add(btnReviews);
        panel.add(btnWebsiteTrafficReport);
        panel.add(btnExit);

        add(panel);
        
        setLocationRelativeTo(null);
    }
}
