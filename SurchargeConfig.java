/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.capstone;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.BufferedReader;
/**
 *
 * @author trana
 */

public class SurchargeConfig {
    private double basePremium;
    private double ageUnder25Surcharge;
    private double ageOver60Discount;
    private double accidentFee;
    private double violationFee;
    private double roadsideAssistanceFee;
    private double rentalCarFee;
    private double semiAnnualFee;
    private double quarterlyFee;
    private double monthlyFee;

    public SurchargeConfig(){
        basePremium = 850.00;
        ageUnder25Surcharge = .15;
        ageOver60Discount = .10;
        accidentFee= 200.00;
        violationFee = 75.00;
        roadsideAssistanceFee = 50.00;
        rentalCarFee = 75.00;
        semiAnnualFee = 25.00;
        quarterlyFee= 50.00;   
        monthlyFee= 75.00;
        
        readConfigFile("config.txt");
    }
    
    
    public final void readConfigFile(String filename){
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                int eq = line.indexOf('=');
                if (eq < 0) continue;

                String key = line.substring(0, eq).trim().toUpperCase();
                String val = line.substring(eq + 1).trim();

                try {
                    switch (key) {
                        case "BASE_PREMIUM": 
                            basePremium = Double.parseDouble(val); 
                            break;
                        case "AGE_UNDER_25_SURCHARGE": 
                            ageUnder25Surcharge = Double.parseDouble(val); 
                            break;
                        case "AGE_OVER_60_DISCOUNT": 
                            ageOver60Discount = Double.parseDouble(val); 
                            break;
                        case "ACCIDENT_FEE": 
                            accidentFee = Double.parseDouble(val); 
                            break;
                        case "VIOLATION_FEE": 
                            violationFee = Double.parseDouble(val); 
                            break;
                        case "ROADSIDE_ASSISTANCE": 
                            roadsideAssistanceFee = Double.parseDouble(val);
                            break;
                        case "RENTAL_CAR_COVERAGE": 
                            rentalCarFee = Double.parseDouble(val);
                            break;
                        case "SEMI_ANNUAL_FEE": 
                            semiAnnualFee = Double.parseDouble(val); 
                            break;
                        case "QUARTERLY_FEE": 
                            quarterlyFee = Double.parseDouble(val); 
                            break;
                        case "MONTHLY_FEE": 
                            monthlyFee = Double.parseDouble(val); 
                            break;
                        default:  ;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid number for " + key + ": " + val);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Config not found; using defaults.");
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }

    public double getBasePremium() {
        return basePremium;
    }

    public double getAgeUnder25Surcharge() {
        return ageUnder25Surcharge;
    }

    public double getAgeOver60Discount() {
        return ageOver60Discount;
    }

    public double getAccidentFee() {
        return accidentFee;
    }

    public double getViolationFee() {
        return violationFee;
    }

    public double getRoadsideAssistanceFee() {
        return roadsideAssistanceFee;
    }

    public double getRentalCarFee() {
        return rentalCarFee;
    }

    public double getSemiAnnualFee() {
        return semiAnnualFee;
    }

    public double getQuarterlyFee() {
        return quarterlyFee;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }
    
    
    
    
    
    
    
    
            
}