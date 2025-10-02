/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Engineer
 */
public class Main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency("SuperCars Rental");

        // Add cars
        agency.addCar(new Car("C1", "Toyota", "Corolla"));
        agency.addCar(new Car("C2", "Honda", "Civic"));
        agency.addCar(new Car("C3", "Ford", "Focus"));

        // Add customers
        agency.addCustomer(new Customer("CU1", "Alice", "0712345678"));
        agency.addCustomer(new Customer("CU2", "Bob", "0723456789"));

        // Rent a car
        RentalTransaction transaction1 = agency.rentCar("C1", "CU1");
        System.out.println(transaction1);

        // Attempt to rent the same car again (should fail)
        RentalTransaction transaction2 = agency.rentCar("C1", "CU2");
        System.out.println(transaction2 == null ? "Car not available!" : transaction2);

        // Return a car
        agency.returnCar(transaction1);
        System.out.println(transaction1);

        // Rent again after returning
        RentalTransaction transaction3 = agency.rentCar("C1", "CU2");
        System.out.println(transaction3);

        // Display all transactions
        System.out.println("\nAll Transactions:");
        for (RentalTransaction t : agency.getTransactions()) {
            System.out.println(t);
        }

        // Display available cars
        System.out.println("\nAvailable Cars:");
        for (Car car : agency.getAvailableCars()) {
            System.out.println(car);
        }
    }
}
