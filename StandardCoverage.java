/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jlb
 */
/**
 * StandardCoverage, also a subclass of Coverage, but for standard level 1.35x multiplier
 */
public class StandardCoverage extends Coverage 
{

    public StandardCoverage() 
    {
        super("Standard", 1.35);
    }

    //Overrides the parent method and return goe to 1.35
    @Override
    public double getMultiplier() 
    {
        return 1.35;
    }
}
