package com.ncrfoodreview.model;

public class Restaurant {
    private String restaurantId;
    private String name;
    private String cuisine;
    private String location;
    private String priceRange;

    public Restaurant() {
    }

    public Restaurant(String restaurantId, String name, String cuisine, String location, String priceRange) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
        this.priceRange = priceRange;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPriceRange() {
        return priceRange;
    }

    public void setPriceRange(String priceRange) {
        this.priceRange = priceRange;
    }
}
