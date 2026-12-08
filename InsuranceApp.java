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
public class InsuranceApp {//main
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
    //JOptionPane occurs
    //all important customer info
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
            try {
                new Customer(name, age,"TX");
                break;
            }
            catch (IllegalArgumentException e){
                displayError("Must be 16-100");
            }
        }
           // Customer test = new Customer ("name", age ,"State");
           // if(test.validateAge()){
          //      break;
         //   }
         //   displayError("Enter correct Age range");
        
        
        while (true){
            license = promptNotEmpty("Enter proper DL Numbers");
            
            try {
                new Customer(name, age,license,"TX","temp",0,0);
                break;
            }
            catch (IllegalArgumentException e){ //if the input isnt valid
                displayError("License needs 8 characters");
            
            }
        }
          //  Customer test = new Customer("Name", age, license,"State","temp",0,0);
          //  if(test.validateLicense()){
          //      break;
          //  }
         //   displayError("License must be 8 characters");
       // }
        while(true){
            state=promptNotEmpty("Enter a state");
            /*Customer test = new Customer("Name", age,state);
            if(test.validateState()){
                break;
            }
            displayError("State must be TX, OK, LA");
        }*/
            try {
                new Customer(name, age,state);
                break;
            } catch (IllegalArgumentException e){
                displayError("Enter correct state");
            
            }
        }
        address= promptNotEmpty("Enter address");
        
        while(true){
            accidents = promptInt("Enter number of accidents"); //promptInt is used so the JOption is expecting an int 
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
        //get info abt the car
    public static Vehicle getVehicleInput(){
        int year;
        double value;
        String make;
        String model;
        
        while(true){
            year = promptInt("Enter year");
          /*  Vehicle test = new Vehicle(year,"Make","Model",1.0);
            if(test.validateYear()){
                break;
            }
            displayError("Enter valid year");
        */
          try {
              new Vehicle(year,"Make","Model",1.0);
              break;
              
          }
          catch (IllegalArgumentException e){
              displayError("Enter year");
          }
    }
        
        make = promptNotEmpty("Enter vehicle make");
        
        model = promptNotEmpty("Enter vehicle model");
        while(true){
            value = promptTwo("Enter estimated value of car");  //prompt two is Joption expecting a double type
           /* Vehicle test = new Vehicle (year,make,model,value);
            if(test.validateValue()){
                break;
            }
            displayError("Vehicle value is invalid");
            */
           try {
               new Vehicle(year,make,model,value);
                       break;
                      
           }
           catch(IllegalArgumentException e){
               displayError("value is invalid");
           }
        }
        return new Vehicle(year,make, model,value);
    }
    
    
    // pick the type of coverage 
    public static Coverage getCoverageSelection(){
        int choice;
        String[] options = {"Basic (1x)","Standard(1.35x)","Premium(1.75x)"}; //array of options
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
    
    //Any additional addons a customer might want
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
    
    //asks the user how the customer wants to pay with options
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
    //saves the input and stamps it 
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
    
    // private helpers that are JOptions that depend on the type of input it wants
    //1. overall error msg
    private static void displayError(String message){
    JOptionPane.showMessageDialog(null,message,"Display Error", JOptionPane.ERROR_MESSAGE);
}
    
    //string int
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
    //string input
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
    //double input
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
