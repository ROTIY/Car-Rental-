
package com.mycompany.carrentals;

import java.util.Scanner;

public class CarRentals {

    
    private static final String[][] cars = new String[10][5];         
    private static final String[][] customers = new String[10][3];   
    private static int carCount = 0;
    private static int customerCount = 0;

    private static final Scanner scanner = new Scanner(System.in);


    private static void addCar() {
        if (carCount >= cars.length) {
            System.out.println("Cannot add more cars - storage full!");
            return;
        }

        System.out.print("Enter car name: ");
        String name = scanner.nextLine();

        System.out.print("Enter car type (e.g. Sedan, SUV): ");
        String type = scanner.nextLine();

        System.out.print("Enter price per day: ");
        String priceStr = scanner.nextLine();
        int price;
        try {
            price = Integer.parseInt(priceStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid price! Car not added.");
            return;
        }

        String id = String.valueOf(carCount + 1);

        cars[carCount][0] = id;          
        cars[carCount][1] = name;        
        cars[carCount][2] = type;         
        cars[carCount][3] = String.valueOf(price); 
        cars[carCount][4] = "0";          

        carCount++;
        System.out.println("Car added successfully! ID = " + id);
    }

    private static void displayCars() {
        if (carCount == 0) {
            System.out.println("No cars registered yet.");
            return;
        }

        System.out.println("\n=== All Cars ===");
        System.out.println("ID  | Name              | Type     | Price/day | Status");
        System.out.println("-----------------------------------------------------");
        for (int i = 0; i < carCount; i++) {
            String status = cars[i][4].equals("0") ? "Available" : "Rented";
            System.out.printf("%-3s | %-17s | %-8s | $%-8s | %s%n",
                    cars[i][0], cars[i][1], cars[i][2], cars[i][3], status);
        }
    }

 
    private static void addCustomer() {
        if (customerCount >= customers.length) {
            System.out.println("Cannot add more customers - storage full!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter customer ID (number): ");
        String id = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        customers[customerCount][0] = id;
        customers[customerCount][1] = name;
        customers[customerCount][2] = phone;

        customerCount++;
        System.out.println("Customer added successfully!");
    }

    private static void displayCustomers() {
        if (customerCount == 0) {
            System.out.println("No customers registered yet.");
            return;
        }

        System.out.println("\n=== All Customers ===");
        System.out.println("ID   | Name              | Phone");
        System.out.println("-----------------------------------");
        for (int i = 0; i < customerCount; i++) {
            System.out.printf("%-4s | %-17s | %s%n",
                    customers[i][0], customers[i][1], customers[i][2]);
        }
    }


    private static void rentCar() {
        if (carCount == 0) {
            System.out.println("No cars available to rent.");
            return;
        }

        displayCars();

        System.out.print("\nEnter car ID to rent: ");
        String input = scanner.nextLine();

        int rentId;
        try {
            rentId = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
            return;
        }

        for (int i = 0; i < carCount; i++) {
            if (Integer.parseInt(cars[i][0]) == rentId) {
                if (cars[i][4].equals("1")) {
                    System.out.println("Sorry, car ID " + rentId + " is already rented.");
                } else {
                    cars[i][4] = "1";
                    System.out.println("Car ID " + rentId + " (" + cars[i][1] + ") rented successfully!");
                }
                return;
            }
        }

        System.out.println("Car with ID " + rentId + " not found.");
    }

   
    public static void main(String[] args) {
        System.out.println("Welcome to Car Rental System");

        while (true) {
            System.out.println("\n1. Add new car");
            System.out.println("2. View all cars");
            System.out.println("3. Add new customer");
            System.out.println("4. View all customers");
            System.out.println("5. Rent a car");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addCar();
                case "2" -> displayCars();
                case "3" -> addCustomer();
                case "4" -> displayCustomers();
                case "5" -> rentCar();
                case "0" -> {
                    System.out.println("Thank you! Goodbye.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
