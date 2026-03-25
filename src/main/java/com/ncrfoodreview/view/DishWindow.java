package com.ncrfoodreview.view;

import com.ncrfoodreview.controller.DishController;
import com.ncrfoodreview.controller.DishTypeController;
import com.ncrfoodreview.model.Dish;
import com.ncrfoodreview.model.DishType;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

// DishWindow provides a GUI for managing dishes (Add, Update, Delete, View)
public class DishWindow extends JFrame {
    private JTextField txtDishId, txtRestaurantId, txtDishName, txtPrice, txtPrepTime;
    private JComboBox<String> cmbDishType;
    private JCheckBox chkVegan, chkVegetarian;
    private JButton btnAdd, btnUpdate, btnDelete, btnView, btnBack;
    private JTextArea txtDisplay;
    private DishController dishController;  // Controller for dish operations
    private DishTypeController dishTypeController;  // Controller for dish type operations

    // Constructor that sets up the GUI components
    public DishWindow() {
        // Initialize controllers
        dishController = new DishController();
        dishTypeController = new DishTypeController();
        
        // Set window properties
        setTitle("Manage Dishes");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create input panel for dish details
        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add labels and text fields for dish information
        inputPanel.add(new JLabel("Dish ID:"));
        txtDishId = new JTextField();
        inputPanel.add(txtDishId);

        inputPanel.add(new JLabel("Restaurant ID:"));
        txtRestaurantId = new JTextField();
        inputPanel.add(txtRestaurantId);

        inputPanel.add(new JLabel("Dish Name:"));
        txtDishName = new JTextField();
        inputPanel.add(txtDishName);

        inputPanel.add(new JLabel("Dish Type:"));
        cmbDishType = new JComboBox<>();
        // Load all available dish types into the combo box
        loadDishTypes();
        inputPanel.add(cmbDishType);

        inputPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        inputPanel.add(txtPrice);

        inputPanel.add(new JLabel("Preparation Time:"));
        txtPrepTime = new JTextField();
        inputPanel.add(txtPrepTime);

        inputPanel.add(new JLabel("Is Vegan?"));
        chkVegan = new JCheckBox();
        inputPanel.add(chkVegan);

        inputPanel.add(new JLabel("Is Vegetarian?"));
        chkVegetarian = new JCheckBox();
        inputPanel.add(chkVegetarian);

        // Add input panel to the frame
        add(inputPanel, BorderLayout.NORTH);

        // Create display area to show dishes
        txtDisplay = new JTextArea();
        txtDisplay.setEditable(false);
        txtDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(txtDisplay), BorderLayout.CENTER);

        // Create button panel for actions
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add Dish");
        btnUpdate = new JButton("Update Dish");
        btnDelete = new JButton("Delete Dish");
        btnView = new JButton("View Dishes");
        btnBack = new JButton("Back");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);
        buttonPanel.add(btnBack);

        add(buttonPanel, BorderLayout.SOUTH);

        // Add action listener for Add button
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get data from text fields
                String dishId = txtDishId.getText();
                String restaurantId = txtRestaurantId.getText();
                String dishName = txtDishName.getText();
                String typeId = (String) cmbDishType.getSelectedItem();
                String priceStr = txtPrice.getText();
                String prepTime = txtPrepTime.getText();
                boolean isVegan = chkVegan.isSelected();
                boolean isVegetarian = chkVegetarian.isSelected();

                // Validate that all required fields are filled
                if (dishId.isEmpty() || restaurantId.isEmpty() || dishName.isEmpty() || 
                    priceStr.isEmpty() || typeId == null) {
                    JOptionPane.showMessageDialog(DishWindow.this, "Please fill in all required fields.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    // Parse price as double
                    double price = Double.parseDouble(priceStr);

                    // Create a new Dish object with the input data
                    Dish dish = new Dish(dishId, restaurantId, typeId, dishName, price, prepTime, isVegan, isVegetarian);

                    // Add the dish to the database
                    if (dishController.addDish(dish)) {
                        JOptionPane.showMessageDialog(DishWindow.this, "Dish Added Successfully!");
                        // Clear all input fields
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(DishWindow.this, "Failed to Add Dish.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    // Show error if price is not a valid number
                    JOptionPane.showMessageDialog(DishWindow.this, "Please enter a valid price.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add action listener for Update button
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get data from text fields
                String dishId = txtDishId.getText();
                String restaurantId = txtRestaurantId.getText();
                String dishName = txtDishName.getText();
                String typeId = (String) cmbDishType.getSelectedItem();
                String priceStr = txtPrice.getText();
                String prepTime = txtPrepTime.getText();
                boolean isVegan = chkVegan.isSelected();
                boolean isVegetarian = chkVegetarian.isSelected();

                // Validate that all required fields are filled
                if (dishId.isEmpty() || restaurantId.isEmpty() || dishName.isEmpty() || 
                    priceStr.isEmpty() || typeId == null) {
                    JOptionPane.showMessageDialog(DishWindow.this, "Please fill in all required fields.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    // Parse price as double
                    double price = Double.parseDouble(priceStr);

                    // Create a new Dish object with the updated data
                    Dish dish = new Dish(dishId, restaurantId, typeId, dishName, price, prepTime, isVegan, isVegetarian);

                    // Update the dish in the database
                    if (dishController.updateDish(dish)) {
                        JOptionPane.showMessageDialog(DishWindow.this, "Dish Updated Successfully!");
                        // Clear all input fields
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(DishWindow.this, "Failed to Update Dish.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    // Show error if price is not a valid number
                    JOptionPane.showMessageDialog(DishWindow.this, "Please enter a valid price.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add action listener for Delete button
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the dish ID to delete
                String dishId = txtDishId.getText();

                // Validate that dish ID is provided
                if (dishId.isEmpty()) {
                    JOptionPane.showMessageDialog(DishWindow.this, "Please enter a Dish ID to delete.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Delete the dish from the database
                if (dishController.deleteDish(dishId)) {
                    JOptionPane.showMessageDialog(DishWindow.this, "Dish Deleted Successfully!");
                    // Clear all input fields
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(DishWindow.this, "Failed to Delete Dish.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add action listener for View button
        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the restaurant ID to view dishes for
                String restaurantId = txtRestaurantId.getText();

                // Validate that restaurant ID is provided
                if (restaurantId.isEmpty()) {
                    JOptionPane.showMessageDialog(DishWindow.this, "Please enter a Restaurant ID to view dishes.", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Retrieve all dishes for the restaurant
                List<Dish> dishes = dishController.getDishesByRestaurant(restaurantId);

                // Display dishes in the text area
                if (dishes.isEmpty()) {
                    txtDisplay.setText("No dishes found for this restaurant.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("DISHES FOR RESTAURANT: ").append(restaurantId).append("\n");
                    sb.append("===============================================\n\n");

                    // Iterate through each dish and display its information
                    for (Dish dish : dishes) {
                        sb.append("Dish ID: ").append(dish.getDishId()).append("\n");
                        sb.append("Name: ").append(dish.getDishName()).append("\n");
                        sb.append("Type ID: ").append(dish.getTypeId()).append("\n");
                        sb.append("Price: ₱").append(String.format("%.2f", dish.getPrice())).append("\n");
                        sb.append("Preparation Time: ").append(dish.getPreparationTime()).append("\n");
                        sb.append("Vegan: ").append(dish.isVegan() ? "Yes" : "No").append("\n");
                        sb.append("Vegetarian: ").append(dish.isVegetarian() ? "Yes" : "No").append("\n");
                        sb.append("-----------------------------------------------\n\n");
                    }

                    txtDisplay.setText(sb.toString());
                }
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

    // Helper method to load all dish types into the combo box
    private void loadDishTypes() {
        // Retrieve all dish types from the database
        List<DishType> dishTypes = dishTypeController.getAllDishTypes();

        // Add each dish type to the combo box
        for (DishType dishType : dishTypes) {
            cmbDishType.addItem(dishType.getTypeId());
        }
    }

    // Helper method to clear all input fields
    private void clearFields() {
        txtDishId.setText("");
        txtRestaurantId.setText("");
        txtDishName.setText("");
        txtPrice.setText("");
        txtPrepTime.setText("");
        chkVegan.setSelected(false);
        chkVegetarian.setSelected(false);
        cmbDishType.setSelectedIndex(0);
    }
}