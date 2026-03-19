package com.ncrfoodreview.view;

import com.ncrfoodreview.controller.RestaurantController;
import com.ncrfoodreview.model.Restaurant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManageRestaurantWindow extends JFrame {
    private JTextField txtId, txtName, txtCuisine, txtLocation, txtPriceRange;
    private JButton btnAdd, btnUpdate, btnDelete, btnBack;
    private RestaurantController controller;

    public ManageRestaurantWindow() {
        controller = new RestaurantController();
        setTitle("Manage Restaurants");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Restaurant ID:"));
        txtId = new JTextField();
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Cuisine:"));
        txtCuisine = new JTextField();
        inputPanel.add(txtCuisine);

        inputPanel.add(new JLabel("Location:"));
        txtLocation = new JTextField();
        inputPanel.add(txtLocation);

        inputPanel.add(new JLabel("Price Range:"));
        txtPriceRange = new JTextField();
        inputPanel.add(txtPriceRange);

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnBack = new JButton("Back");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnBack);

        add(buttonPanel, BorderLayout.SOUTH);

        // Action Listeners
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Restaurant r = getRestaurantFromFields();
                if (controller.addRestaurant(r)) {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Restaurant Added Successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Failed to Add Restaurant.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Restaurant r = getRestaurantFromFields();
                if (controller.updateRestaurant(r)) {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Restaurant Updated Successfully!");
                } else {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Failed to Update Restaurant.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = txtId.getText();
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Please enter a Restaurant ID to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (controller.deleteRestaurant(id)) {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Restaurant Deleted Successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(ManageRestaurantWindow.this, "Failed to Delete Restaurant.", "Error", JOptionPane.ERROR_MESSAGE);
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

    private Restaurant getRestaurantFromFields() {
        return new Restaurant(
                txtId.getText(),
                txtName.getText(),
                txtCuisine.getText(),
                txtLocation.getText(),
                txtPriceRange.getText()
        );
    }
    
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCuisine.setText("");
        txtLocation.setText("");
        txtPriceRange.setText("");
    }
}
