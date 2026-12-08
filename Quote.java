/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

//Business logic class for Scenario 1, Quote
/**
 *
 * @author jlb
 */
public class Quote 
{

    //Constants
    private static final String ROADSIDE_NAME = "Roadside Assistance";
    private static final String RENTAL_NAME = "Rental Car Coverage";
    private static final String DEFAULT_PLAN = "Annual";
    private static final int FIRST_POLICY_NUMBER = 1000;

    private static int policyCounter = FIRST_POLICY_NUMBER;

    // The required instance fields
    private Customer customer;
    private Vehicle vehicle;
    private Coverage coverage;      
    private String[] addOns;        
    private String paymentPlan;
    private double totalPremium;
    private String policyNumber;

    // Private fields, these are extra 
    private double basePremium;
    private double ageAdjustment;   
    private double accidentCost;
    private double violationCost;
    private double subtotal;        
    private double afterMultiplier;
    private double[] addOnFees;     
    private double addOnCost;       
    private double paymentFee;
    private LocalDateTime quoteDateTime;

    // Constructors

    public Quote(Customer customer, Vehicle vehicle, Coverage coverage,
                 String[] addOns, String paymentPlan, SurchargeConfig config) 
    {
        this.customer = customer;
        this.vehicle = vehicle;
        this.coverage = coverage;

        // The add-on arrays can not be null
        if (addOns == null) 
        {
            this.addOns = new String[0];
        } else 
        {
            this.addOns = addOns.clone();
        }

        // If the payment plan is missing it goes back to default
        if (paymentPlan == null) 
        {
            this.paymentPlan = DEFAULT_PLAN;
        } else 
        {
            this.paymentPlan = paymentPlan.trim();
        }

        this.quoteDateTime = LocalDateTime.now();
        calculatePremium(config);
        this.policyNumber = generatePolicyNumber();
    }

    public Quote(Customer customer, Vehicle vehicle, Coverage coverage,
                 SurchargeConfig config) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.coverage = coverage;
        this.addOns = new String[0];
        this.paymentPlan = DEFAULT_PLAN;
        this.quoteDateTime = LocalDateTime.now();
        calculatePremium(config);
        this.policyNumber = generatePolicyNumber();
    }

    // Premium caculation
    public void calculatePremium(SurchargeConfig config) 
    {
        resetBreakdown();

        try 
        {
            double premium = config.getBasePremium();
            basePremium = premium;

            int age = customer.getAge();
            if (age < 25) 
            {
                ageAdjustment = basePremium * config.getAgeUnder25Surcharge();
                premium += ageAdjustment;
            } else if (age > 60) 
            {
                double discount = basePremium * config.getAgeOver60Discount();
                premium -= discount;
                ageAdjustment = -discount;
            }

            accidentCost = customer.getAccidents() * config.getAccidentFee();
            premium += accidentCost;
            violationCost = customer.getViolations() * config.getViolationFee();
            premium += violationCost;
            subtotal = premium;

            premium *= coverage.getMultiplier();
            afterMultiplier = premium;

            addOnFees = new double[addOns.length];
            for (int i = 0; i < addOns.length; i++) 
            {
                double fee = 0;
                if (ROADSIDE_NAME.equals(addOns[i])) 
                {
                    fee = config.getRoadsideAssistanceFee();
                } else if (RENTAL_NAME.equals(addOns[i])) 
                {
                    fee = config.getRentalCarFee();
                }
                addOnFees[i] = fee;
                addOnCost += fee;
                premium += fee;
            }
            
            switch (paymentPlan) 
            {
                case "Semi-Annual":
                    paymentFee = config.getSemiAnnualFee();
                    break;
                case "Quarterly":
                    paymentFee = config.getQuarterlyFee();
                    break;
                case "Monthly":
                    paymentFee = config.getMonthlyFee();
                    break;
                case "Annual":
                default:
                    paymentFee = 0;     
                    break;
            }
            premium += paymentFee;

            totalPremium = premium;

        } catch (NullPointerException e) 
        {
            System.out.println("Unable to calculate premium: customer, coverage, "
                    + "or configuration data is missing. Premium set to $0.00.");
            resetBreakdown();
            totalPremium = 0;
        }
    }

    private void resetBreakdown() 
    {
        basePremium = 0;
        ageAdjustment = 0;
        accidentCost = 0;
        violationCost = 0;
        subtotal = 0;
        afterMultiplier = 0;
        addOnCost = 0;
        paymentFee = 0;
        totalPremium = 0;
        addOnFees = new double[addOns == null ? 0 : addOns.length];
    }
    
    public static String generatePolicyNumber() 
    {
        LocalDateTime now = LocalDateTime.now();

        String number = String.format("MS%d%02d%02d%02d%02d%d",
                now.getYear(),
                now.getMonthValue(),
                now.getDayOfMonth(),
                now.getHour(),
                now.getMinute(),
                policyCounter);

        policyCounter += 1;     // ready for the next quote
        return number;
    }

    //On this quote it returns the customer
    public Customer getCustomer() 
    {
        return customer;
    }

    //On this quote it returns the vehicle
    public Vehicle getVehicle() 
    {
        return vehicle;
    }

    //The return can either be basic, standard, or premium
    public Coverage getCoverage() 
    {
        return coverage;
    }

    public String[] getAddOns() 
    {
        return addOns.clone();
    }

    public String getPaymentPlan() 
    {
        return paymentPlan;
    }

    public double getTotalPremium() 
    {
        return totalPremium;
    }

    //Returns the quote's policy number
    public String getPolicyNumber() 
    {
        return policyNumber;
    }

    public static int getPolicyCounter() 
    {
        return policyCounter;
    }

    @Override
    public String toString() 
    {
        if (customer == null || vehicle == null || coverage == null) 
        {
            return "Quote unavailable: customer, vehicle, or coverage data is missing.";
        }

        String bar = "===========================================";
        String dateText = quoteDateTime.format(
                DateTimeFormatter.ofPattern("MMMM d, yyyy h:mm:ss a", Locale.US));

        String text = bar + "\n"
                + "     METRO SHIELD INSURANCE QUOTE\n"
                + bar + "\n"
                + "Policy Number: " + policyNumber + "\n"
                + "Quote Date: " + dateText + "\n"
                + "\n";

        // This is the customer block
        text += "CUSTOMER INFORMATION:\n"
                + row("Name", customer.getName())
                + row("Age", String.valueOf(customer.getAge()))
                + row("License", customer.getLicenseNumber())
                + row("State", stateName(customer.getState()))
                + row("Address", customer.getAddress())
                + row("Accidents", String.valueOf(customer.getAccidents()))
                + row("Violations", String.valueOf(customer.getViolations()))
                + "\n";

        // This is the vehicle block
        text += "VEHICLE INFORMATION:\n"
                + vehicle.getYear() + " " + vehicle.getMake() + " "
                + vehicle.getModel() + "\n"
                + "Value: " + money(vehicle.getEstimatedValue()) + "\n"
                + "\n";

        String ageLabel = "Age Surcharge";
        if (ageAdjustment < 0) {
            ageLabel = "Age Discount";
        }
        text += "COVERAGE DETAILS:\n"
                + row("Coverage Level", String.format("%s (%.2fx)",
                        coverage.getCoverageType(), coverage.getMultiplier()))
                + row("Base Premium", money(basePremium))
                + row(ageLabel, money(ageAdjustment))
                + row("Accidents", money(accidentCost))
                + row("Violations", money(violationCost))
                + row("Subtotal", money(subtotal))
                + row("After Multiplier", money(afterMultiplier))
                + "\n";

        text += "OPTIONAL ADD-ONS:\n";
        if (addOns.length == 0) 
        {
            text += "None selected\n";
        } else 
        {
            for (int i = 0; i < addOns.length; i++) 
            {
                text += "- " + addOns[i] + ": " + money(addOnFees[i]) + "\n";
            }
        }
        text += "\n";

        text += "PAYMENT PLAN:\n"
                + row("Plan", paymentPlan)
                + row("Processing Fee", money(paymentFee))
                + "\n"
                + bar + "\n"
                + "TOTAL ANNUAL PREMIUM: " + money(totalPremium) + "\n"
                + bar;

        return text;
    }

    private String row(String label, String value) 
    {
        return String.format("%-21s%s\n", label + ":", value);
    }

    private String money(double amount) 
    {
        if (amount < 0) 
        {
            return String.format("-$%,.2f", -amount);
        }
        return String.format("$%,.2f", amount);
    }
    
    private String stateName(String abbreviation) 
    {
        if (abbreviation == null) 
        {
            return "Not Provided";
        }
        switch (abbreviation.trim().toUpperCase()) 
        {
            case "TX":
                return "Texas";
            case "LA":
                return "Louisiana";
            case "OK":
                return "Oklahoma";
            default:
                return abbreviation;
        }
    }
}

