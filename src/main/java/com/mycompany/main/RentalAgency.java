/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Engineer
 */
import java.util.ArrayList;
import java.util.List;

public class RentalAgency {
    private String agencyName;
    private List<Car> cars;
    private List<Customer> customers;
    private List<RentalTransaction> transactions;

    public RentalAgency(String agencyName) {
        this.agencyName = agencyName;
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    // Car Management
    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    // Customer Management
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer findCustomerById(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) return c;
        }
        return null;
    }

    // Rental Management
    public RentalTransaction rentCar(String carId, String customerId) {
        Car car = null;
        for (Car c : cars) {
            if (c.getCarId().equals(carId) && c.isAvailable()) {
                car = c;
                break;
            }
        }

        Customer customer = findCustomerById(customerId);

        if (car != null && customer != null) {
            RentalTransaction transaction = new RentalTransaction(car, customer, java.time.LocalDate.now());
            transactions.add(transaction);
            return transaction;
        } else {
            return null;
        }
    }

    public void returnCar(RentalTransaction transaction) {
        transaction.returnCar(java.time.LocalDate.now());
    }

    public List<RentalTransaction> getTransactions() {
        return transactions;
    }
}
