/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.capstone;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileWriter;
/**
 *
 * @author trana
 */
public class InsuranceApp {
    public static void main(String[] args){
        SurchargeConfig config = new SurchargeConfig();
        Customer customer = getUserInput();
        Vehicle vehicle = getVehicleInput();
        Coverage coverage= getCoverageSelection();
        String[] addOns = getAddOns();
        String paymentPlan = getPaymentPlan();
        
       
        Quote quote = new Quote(customer, vehicle, coverage, addOns, paymentPlan, config);
        
        
        displayAndSave(quote);
    }
    
    public static Customer getUserInput(){
        int age;
        String license;
        String state;
        int accidents;
        int violations;
        String address;
        
        String name = promptNotEmpty("Enter name:");
        while (true){
            age = promptInt("Enter customer age");
            Customer test = new Customer ("name", age ,"State");
            if(test.validateAge()){
                break;
            }
            displayError("Enter correct Age range");
        
        
    }
        while (true){
            license = promptNotEmpty("Enter proper DL Numbers");
            Customer test = new Customer("Name", age, license,"State","temp",0,0);
            if(test.validateLicense()){
                break;
            }
            displayError("License must be 8 characters");
        }
        while(true){
            state=promptNotEmpty("Enter a state");
            Customer test = new Customer("Name", age,state);
            if(test.validateState()){
                break;
            }
            displayError("State must be TX, OK, LA");
        }
        address= promptNotEmpty("Enter address");
        
        while(true){
            accidents = promptInt("Enter number of accidents");
            if(accidents>=0){
                break;
            }
            displayError("Number of accidents is not correctly inputted");
        }
        while (true){
            violations = promptInt("Enter number of violations");
            if(violations>=0){
                break;
            }
            displayError("Number of violations is not correctly inputted");
        }
        return new Customer(name,age,license,state,address,accidents,violations);
    }
        
    public static Vehicle getVehicleInput(){
        int year;
        double value;
        String make;
        String model;
        
        while(true){
            year = promptInt("Enter year");
            Vehicle test = new Vehicle(year,"Make","Model",1.0);
            if(test.validateYear()){
                break;
            }
            displayError("Enter valid year");
        
    }
        
        make = promptNotEmpty("Enter vehicle make");
        
        model = promptNotEmpty("Enter vehicle model");
        while(true){
            value = promptTwo("Enter estimated value of car");
            Vehicle test = new Vehicle (year,make,model,value);
            if(test.validateValue()){
                break;
            }
            displayError("Vehicle value is invalid");
        }
        return new Vehicle(year,make, model,value);
    }
    public static Coverage getCoverageSelection(){
        int choice;
        String[] options = {"Basic (1x)","Standard(1.35x)","Premium(1.75x)"};
        Coverage coverage;
        do {
            choice = JOptionPane.showOptionDialog(null,"Select coverage level","Coverage level", JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if (choice ==JOptionPane.CLOSED_OPTION){
                displayError("Choose coverage level");
            }
        }
        while(choice ==JOptionPane.CLOSED_OPTION);
        switch(choice){
            case 0:
                coverage = new BasicCoverage();
                break;
            case 1:
                coverage = new StandardCoverage();
                break;
            case 2:
                coverage = new PremiumCoverage();
                break;
            default:
                coverage = new BasicCoverage();
        }
        return coverage;
                
    }
    public static String[] getAddOns(){
        int count;
        String[] selected = new String[2];
        count =0;
        
        int roadside =JOptionPane.showConfirmDialog(null,"Add roadside Assistance?","Add on",JOptionPane.YES_NO_OPTION);
        if (roadside == JOptionPane.YES_OPTION){
            selected[count]="Roadside Assistance";
            count++;
        }
        
        int rental = JOptionPane.showConfirmDialog(null,"Add rental car coverage","Add on",JOptionPane.YES_NO_OPTION);
        if (rental==JOptionPane.YES_OPTION){
            selected[count]="Rental Car Coverage";
            count++;
        }
        String[] resultsChosen =new String[count];
        for(int i =0;i<count;i++){
            resultsChosen[i]=selected[i];
        }
        return resultsChosen;
    }
    public static String getPaymentPlan(){
        int choice;
        String[] Options= {"Annual","Semi-Annual","Quarterly","Monthly"};
        
        do {
            choice = JOptionPane.showOptionDialog(null,"Select plan","Payment Plan", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, Options,Options[0]);
            if (choice== JOptionPane.CLOSED_OPTION){
                displayError("Select a plan");
            }
        } while(choice ==JOptionPane.CLOSED_OPTION);
        
        return Options[choice];
    
    }
    
    public static void displayAndSave(Quote quote){
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy h:mm:ss a");
        String timestamp = LocalDateTime.now().format(formatter);
        
        JOptionPane.showMessageDialog(null, quote.toString(),"Metro Shield Insurance Quote", JOptionPane.INFORMATION_MESSAGE);
        
        try(PrintWriter write = new PrintWriter(new FileWriter("quotes.txt",true))){
            write.println("Quote Date: "+timestamp);
            write.println(quote.toString());
            write.println();
            
        }
        catch(IOException e){
            displayError("Could not save quote "+e.getMessage());
        }
    }
    
    
    private static void displayError(String message){
    JOptionPane.showMessageDialog(null,message,"Display Error", JOptionPane.ERROR_MESSAGE);
}
    private static int promptInt(String message){
        while (true){
            String input = JOptionPane.showInputDialog(null,message);
            if(input==null){
                /*break;*/
                System.exit(0);
            }
            try{
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e){
                displayError("Enter whole number");
            }
        }
    }
    private static String promptNotEmpty(String message){
        while(true){
            String input = JOptionPane.showInputDialog(null,message);
            if(input==null){
               /* break;*/
               System.exit(0);
            }
            if (!input.trim().isEmpty()){
                return input.trim();
            }
            displayError("This is blank");
        }
    }
   private static double promptTwo(String message){  /*2 decimal point*/
    while(true){
        String input= JOptionPane.showInputDialog(null,message);
        if (input==null){
           /* break;*/
           System.exit(0);
        }
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e){
            displayError("Include decimal point");
        }
       /*if(!input.trim().isEmpty()){
            return input.trim();
        }
        displayError("Fill input");*/
    }
}
}
