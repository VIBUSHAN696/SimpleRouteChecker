/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */



public class Graph {

    private City[] cities;
    private boolean[][] roads;
    private int cityCount;

    private static final int MAX = 100;

    public Graph() {
        cities = new City[MAX];
        roads = new boolean[MAX][MAX];
        cityCount = 0;
    }

    public boolean addCity(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        name = name.trim();

        if (getCityIndex(name) != -1) {
            return false;
        }

        if (cityCount >= MAX) {
            return false;
        }

        cities[cityCount] = new City(name);
        cityCount++;

        return true;
    }

    public boolean addRoad(String city1, String city2) {

        int index1 = getCityIndex(city1);
        int index2 = getCityIndex(city2);

        if (index1 == -1 || index2 == -1) {
            return false;
        }

        if (index1 == index2) {
            return false;
        }

        roads[index1][index2] = true;
        roads[index2][index1] = true;

        return true;
    }

    public int getCityIndex(String name) {

        for (int i = 0; i < cityCount; i++) {

            if (cities[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    public String getCityName(int index) {
        return cities[index].getName();
    }

    public int getCityCount() {
        return cityCount;
    }

    public boolean hasRoad(int city1, int city2) {
        return roads[city1][city2];
    }

    public String[] getAllCities() {

        String[] result = new String[cityCount];

        for (int i = 0; i < cityCount; i++) {
            result[i] = cities[i].getName();
        }

        return result;
    }
}

