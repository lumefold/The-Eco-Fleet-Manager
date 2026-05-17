package com.fleet.models;

// 📌 ABSTRACTION: You can't create a "Generic Vehicle" object. 
// It's just a template for others.
public abstract class Vehicle {
    private String plateNumber; // 📌 ENCAPSULATION: Private variable
    protected String model;      // 📌 ACCESS MODIFIER: Protected (Subclasses can see this)
    
    // 📌 CONSTRUCTOR
    public Vehicle(String plateNumber, String model) {
        this.plateNumber = plateNumber;
        this.model = model;
    }

    // 📌 GETTERS/SETTERS (Encapsulation)
    public String getPlateNumber() { return plateNumber; }
    
    // 📌 ABSTRACT METHOD: Every vehicle must "fuel up," but they do it differently.
    public abstract void fuelUp();

    public void displayInfo() {
        System.out.print("Plate: " + plateNumber + " | Model: " + model);
    }
}