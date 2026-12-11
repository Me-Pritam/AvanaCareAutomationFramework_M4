package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class GroupExecutionClassSecond
{
    @Test(groups = "System")
    public void m7()
    {
        Reporter.log("This is method 7",true);
    }

    @Test(groups = "System")
    public void m8()
    {
        Reporter.log("This is method 8",true);
    }

    @Test(groups = "System")
    public void m9()
    {
        Reporter.log("This is method 9",true);
    }

    @Test(groups = {"System","Integration"})
    public void m10()
    {
        Reporter.log("This is method 10",true);
    }

    @Test(groups = "System")
    public void m11()
    {
        Reporter.log("This is method 11",true);
    }

    @Test(groups = "System")
    public void m12()
    {
        Reporter.log("This is method 12",true);
    }
}
