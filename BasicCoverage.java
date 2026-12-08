

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jlb
 */
/**
 * BasicCoverage, Subclass of Coverage for the basic 1.0x multiplier 
 */
public class BasicCoverage extends Coverage 
{
    
    public BasicCoverage() 
    {
        super("Basic", 1.0);
    }

    //Override the parent class
    @Override
    public double getMultiplier() 
    {
        return 1.0;
    }
}
