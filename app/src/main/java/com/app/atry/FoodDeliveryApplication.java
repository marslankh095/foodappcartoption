package com.app.atry;

import android.app.Application;
import java.util.ArrayList;
import java.util.List;

public class FoodDeliveryApplication extends Application {
    private List<Restaurant> restaurants;
    
    @Override
    public void onCreate() {
        super.onCreate();
        initializeRestaurants();
    }

    private void initializeRestaurants() {
        restaurants = new ArrayList<>();
        // Initializing the list of all restaurants
        restaurants.add(new Restaurant("Pizza Hut", "Italian Cuisine", 4.5f, "Bolshaya Konyushennaya St., 12"));
        restaurants.add(new Restaurant("Sushi Lav", "Japanese Cuisine", 4.7f, "Nevsky Prospect, 45"));
        restaurants.add(new Restaurant("Burger King", "American Cuisine", 4.2f, "Ligovsky Prospect, 67"));
        restaurants.add(new Restaurant("Point of Food", "Russian Cuisine", 4.6f, "Lenina St., 89"));
        restaurants.add(new Restaurant("Tasty and Point", "European Cuisine", 4.3f, "Gorokhovaya St., 34"));
        restaurants.add(new Restaurant("Dodo Pizza", "Italian Cuisine", 4.8f, "Petergof Highway, 56"));
        restaurants.add(new Restaurant("Chinese Courtyard", "Chinese Cuisine", 4.4f, "Moskovsky Prospect, 78"));
        restaurants.add(new Restaurant("McDonald's", "Fast Food", 4.1f, "Nevsky Prospect, 102"));
    }

    
    public List<Restaurant> getRestaurants() {
        return restaurants;
    }
}