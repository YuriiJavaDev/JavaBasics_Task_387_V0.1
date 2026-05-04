package com.yurii.pavlenko.app;

import com.yurii.pavlenko.catalog.models.City;

/**
 * Main application for the city catalog system.
 */
public class CatalogLauncherApp {

    public static void main(String[] args) {
        // Create two City objects with exactly the same values
        City city1 = new City("Paris", 2148327);
        City city2 = new City("Paris", 2148327);

        // In a record, the equals() method compares components by value
        boolean areEqual = city1.equals(city2);

        // Print the result of the comparison: true
        System.out.println(areEqual);
    }
}