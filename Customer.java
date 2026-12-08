/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capstone;

/**
 *
 * @author sindh
 */
public class Customer {

    private String name;
    private int age;
    private String licenseNumber;
    private String state;
    private String address;
    private int accidents;
    private int violations;

    // Constructor 1: All customer information
    public Customer(String name, int age, String licenseNumber,
                    String state, String address,
                    int accidents, int violations) {

        this.name = name;
        this.age = age;
        this.licenseNumber = licenseNumber;
        this.state = state;
        this.address = address;
        this.accidents = accidents;
        this.violations = violations;

        if (!validateAge()) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 100.");
        }

        if (!validateState()) {
            throw new IllegalArgumentException(
                    "State must be TX, LA, or OK.");
        }

        if (!validateLicense()) {
            throw new IllegalArgumentException(
                    "License must contain 8 letters or digits.");
        }

        if (accidents < 0 || violations < 0) {
            throw new IllegalArgumentException(
                    "Accidents and violations cannot be negative.");
        }
    }

    // Constructor 2: Basic customer information
    public Customer(String name, int age, String state) {

        this.name = name;
        this.age = age;
        this.state = state;
        this.licenseNumber = "Not Provided";
        this.address = "Not Provided";
        this.accidents = 0;
        this.violations = 0;

        if (!validateAge()) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 100.");
        }

        if (!validateState()) {
            throw new IllegalArgumentException(
                    "State must be TX, LA, or OK.");
        }
    }

    // Validate customer age
    public boolean validateAge() {
        return age >= 16 && age <= 100;
    }

    // Validate customer state
    public boolean validateState() {

        if (state == null) {
            return false;
        }

        switch (state) {
            case "TX":
            case "LA":
            case "OK":
                return true;
            default:
                return false;
        }
    }

    // Validate driver's license
    public boolean validateLicense() {

        if (licenseNumber == null || licenseNumber.length() != 8) {
            return false;
        }

        for (int i = 0; i < licenseNumber.length(); i++) {

            if (!Character.isLetterOrDigit(licenseNumber.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // Format customer information
    @Override
    public String toString() {

        return String.format(
                "%-15s %s%n%-15s %d%n%-15s %s%n%-15s %s%n"
                + "%-15s %s%n%-15s %d%n%-15s %d%n",
                "Name:", name,
                "Age:", age,
                "License:", licenseNumber,
                "State:", state,
                "Address:", address,
                "Accidents:", accidents,
                "Violations:", violations);
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getState() {
        return state;
    }

    public String getAddress() {
        return address;
    }

    public int getAccidents() {
        return accidents;
    }

    public int getViolations() {
        return violations;
    }
}
