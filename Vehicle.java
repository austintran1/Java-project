package com.capstone;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sindh
 */

import java.time.LocalDate;

public class Vehicle {

    private int year;
    private String make;
    private String model;
    private double estimatedValue;

    // Constructor
    public Vehicle(int year, String make, String model,
                   double estimatedValue) {

        this.year = year;
        this.make = make.trim();
        this.model = model.trim();
        this.estimatedValue = estimatedValue;

        if (this.make.isEmpty() || this.model.isEmpty()) {
            throw new IllegalArgumentException(
                    "Make and model cannot be empty.");
        }

        // Capitalize the first letter of make and model
        this.make = this.make.substring(0, 1).toUpperCase()
                + this.make.substring(1);

        this.model = this.model.substring(0, 1).toUpperCase()
                + this.model.substring(1);

        // Validate vehicle information
        if (!validateYear()) {
            throw new IllegalArgumentException(
                    "Invalid vehicle year.");
        }

        if (!validateValue()) {
            throw new IllegalArgumentException(
                    "Vehicle value must be positive and finite.");
        }
    }

    // Validate vehicle year
    public boolean validateYear() {

        int currentYear = LocalDate.now().getYear();

        return year >= 1900 && year <= currentYear + 1;
    }

    // Validate estimated vehicle value
    public boolean validateValue() {

        return estimatedValue > 0
                && Double.isFinite(estimatedValue);
    }

    // Format vehicle information
    @Override
    public String toString() {

        return String.format(
                "%d %s %s%nValue: $%,.2f%n",
                year, make, model, estimatedValue);
    }

    // Getter methods
    public int getYear() {
        return year;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public double getEstimatedValue() {
        return estimatedValue;
    }
}
