package com.ncrfoodreview.model;

// DishType model class represents a category of dishes (e.g., Appetizers, Main Course)
public class DishType {
    private String typeId;        // Unique identifier for the dish type
    private String typeName;      // Name of the dish type

    // Default constructor with no parameters
    public DishType() {
    }

    // Parameterized constructor that initializes all fields
    public DishType(String typeId, String typeName) {
        this.typeId = typeId;
        this.typeName = typeName;
    }

    // Getter for typeId
    public String getTypeId() {
        return typeId;
    }

    // Setter for typeId
    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    // Getter for typeName
    public String getTypeName() {
        return typeName;
    }

    // Setter for typeName
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }
}