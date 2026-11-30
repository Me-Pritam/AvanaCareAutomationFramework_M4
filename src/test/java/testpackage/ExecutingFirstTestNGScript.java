package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ExecutingFirstTestNGScript
{
    @Test
    public void m1()
    {
        Reporter.log("This is the M1 Method",true);
    }

    @Test
    public void m2()
    {
        Reporter.log("This the M2 Method",true);
    }

    @Test
    public void m3()
    {
        Reporter.log("This is the M3 Method",true);
    }
}
