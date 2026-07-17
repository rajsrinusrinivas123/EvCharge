package com.example.evcharge;

public class Vehicle {

    private String name;
    private int image;

    public Vehicle(String name, int image) {
        this.name = name;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }
}