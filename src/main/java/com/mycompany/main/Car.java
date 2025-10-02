/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Engineer
 */
public class Car {
    private String carId;
    private String make;
    private String model;
    private boolean available;

    public Car(String carId, String make, String model) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.available = true;
    }

    // Getters and Setters
    public String getCarId() {
        return carId;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return make + " " + model + " (ID: " + carId + ") - " + (available ? "Available" : "Rented");
    }
}
