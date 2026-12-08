/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jlb
 */

// The baseclass for coverage-level for Scenario 1

public class Coverage 
{

    // The subclasses are protected and can be seen, but the other classes have to use getters
    protected String coverageType;
    protected double multiplier;

    //Coverage level is created
    public Coverage(String coverageType, double multiplier) 
    {
        this.coverageType = coverageType;
        this.multiplier = multiplier;
    }
    
    public double getMultiplier() 
    {
        return multiplier;
    }

    public String getCoverageType() 
    {
        return coverageType;
    }
}    
