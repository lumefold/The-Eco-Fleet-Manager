package com.fleet.app;

import com.fleet.models.*; // 📌 IMPORTING PACKAGE
import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    public static void main(String[] args) {
        // 📌 ARRAYLIST: To store our fleet
        ArrayList<Vehicle> myFleet = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        System.out.println("=== 🚛 Welcome to Eco-Fleet Manager ===");

        try {
            // 📌 USER INPUT: Scanner
            System.out.print("Enter Electric Car Plate: ");
            String plate = input.nextLine();
            
            System.out.print("Enter Model Name: ");
            String model = input.nextLine();

            // 📌 POLYMORPHISM: Storing an ElectricCar in a Vehicle reference
            Vehicle myCar = new ElectricCar(plate, model, 50);
            myFleet.add(myCar);

            System.out.println("\n--- Current Fleet Status ---");
            for (Vehicle v : myFleet) {
                v.displayInfo(); // 📌 POLYMORPHISM: Calls the correct version of displayInfo
                v.fuelUp();      // 📌 POLYMORPHISM: Calls the correct version of fuelUp
            }

        } catch (Exception e) {
            // 📌 EXCEPTION HANDLING: Catching any input errors
            System.out.println("❌ Error: Invalid input provided!");
        } finally {
            input.close();
            System.out.println("System closed.");
        }
    }
}