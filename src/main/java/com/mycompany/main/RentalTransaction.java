/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Engineer
 */
import java.time.LocalDate;

public class RentalTransaction {
    private Car car;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private boolean active;

    public RentalTransaction(Car car, Customer customer, LocalDate rentalDate) {
        this.car = car;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.active = true;
        car.setAvailable(false); // Car is now rented
    }

    public void returnCar(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.active = false;
        car.setAvailable(true);
    }

    // Getters
    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return "Transaction: " + car + " rented by " + customer + " on " + rentalDate + (active ? " (Active)" : " (Returned on " + returnDate + ")");
    }
}
