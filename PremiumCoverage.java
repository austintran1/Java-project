/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jlb
 */
/**
 * PremiumCoverage, subclass of coverage for premium level at 1.75x multiplier
 */
public class PremiumCoverage extends Coverage 
{

    public PremiumCoverage() 
    {
        super("Premium", 1.75);
    }

    //Override the parent method to return to multiplier level of 1.75
    @Override
    public double getMultiplier() 
    {
        return 1.75;
    }
}
