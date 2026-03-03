package com.example.listycity_lab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }

        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;

        Collections.sort(list);
        return list;
    }

    /**
     * Checks if city present in the list
     * @param city
     * Candidate city to check
     * @return
     * Return true if city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        List<City> list = cities;

        return list.contains(city);
    }

    /**
     * This removes a city from the list if the city exists
     * @param city
     * This is a candidate city to delete
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }

        cities.remove(city);
    }

    /**
     * Count the number of cities in the list
     * @return
     * Return number of cities as an int
     */
    public int countCities() {
        List<City> list = cities;
        int count = list.size();

        return count;
    }
}
