package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.RestaurantDAO;
import com.ncrfoodreview.model.Restaurant;

import java.util.List;

public class RestaurantController {
    private RestaurantDAO restaurantDAO;

    public RestaurantController() {
        this.restaurantDAO = new RestaurantDAO();
    }

    public boolean addRestaurant(Restaurant restaurant) {
        return restaurantDAO.addRestaurant(restaurant);
    }

    public boolean updateRestaurant(Restaurant restaurant) {
        return restaurantDAO.updateRestaurant(restaurant);
    }

    public boolean deleteRestaurant(String restaurantId) {
        return restaurantDAO.deleteRestaurant(restaurantId);
    }

    public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
        return restaurantDAO.getRestaurantsByCuisine(cuisine);
    }
}
