package com.fleet.models;

// 📌 INHERITANCE: ElectricCar IS-A Vehicle
public class ElectricCar extends Vehicle {
    private int batteryLevel;

    public ElectricCar(String plate, String model, int battery) {
        super(plate, model); // 📌 Calling Parent Constructor
        this.batteryLevel = battery;
    }

    // 📌 METHOD OVERRIDING: Specific implementation for Electric
    @Override
    public void fuelUp() {
        System.out.println("🔌 Charging battery to 100%...");
        this.batteryLevel = 100;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Use parent info
        System.out.println(" | Type: Electric | Battery: " + batteryLevel + "%");
    }
}