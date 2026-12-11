package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class GroupExecutionClassOne
{
    @Test(groups = "Integration")
    public void m1()
    {
        Reporter.log("This is method 1",true);
    }

    @Test(groups = "Integration")
    public void m2()
    {
        Reporter.log("This is method 2",true);
    }

    @Test(groups = "Integration")
    public void m4()
    {
        Reporter.log("This is method 4",true);
    }

    @Test(groups = {"System","Integration"})
    public void m5()
    {
        Reporter.log("This is method 5",true);
    }

    @Test(groups = "Integration")
    public void m6()
    {
        Reporter.log("This is method 6",true);
    }

    @Test(groups = "Integration")
    public void m3()
    {
        Reporter.log("This is method 3",true);
    }
}
