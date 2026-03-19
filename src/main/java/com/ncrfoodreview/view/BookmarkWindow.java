package com.ncrfoodreview.view;

import com.ncrfoodreview.controller.BookmarkController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookmarkWindow extends JFrame {
    private JTextField txtUserId, txtRestaurantId;
    private JButton btnConfirm, btnBack;
    private BookmarkController controller;

    public BookmarkWindow() {
        controller = new BookmarkController();
        setTitle("Add Bookmark");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("User ID:"));
        txtUserId = new JTextField();
        inputPanel.add(txtUserId);

        inputPanel.add(new JLabel("Restaurant ID:"));
        txtRestaurantId = new JTextField();
        inputPanel.add(txtRestaurantId);

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnConfirm = new JButton("Confirm Bookmark");
        btnBack = new JButton("Back");

        buttonPanel.add(btnConfirm);
        buttonPanel.add(btnBack);

        add(buttonPanel, BorderLayout.SOUTH);

        btnConfirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userId = txtUserId.getText();
                String restaurantId = txtRestaurantId.getText();

                if (userId.isEmpty() || restaurantId.isEmpty()) {
                    JOptionPane.showMessageDialog(BookmarkWindow.this, "Please fill in all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (controller.addBookmark(userId, restaurantId)) {
                    JOptionPane.showMessageDialog(BookmarkWindow.this, "Bookmark Added Successfully!");
                    txtUserId.setText("");
                    txtRestaurantId.setText("");
                } else {
                    JOptionPane.showMessageDialog(BookmarkWindow.this, "Failed to Add Bookmark. (Check if User ID exists)", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        setLocationRelativeTo(null);
    }
}
