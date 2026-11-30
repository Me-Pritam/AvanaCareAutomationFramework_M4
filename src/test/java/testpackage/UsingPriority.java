package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingPriority
{
    @Test(priority = -1)
    public void logIn()
    {
        Reporter.log("LogIn is Successful",true);
    }

    @Test(priority = 1)
    public void friendRequest()
    {
        Reporter.log("Friend is sent successfully",true);
    }

    @Test(priority = 1)
    public void getNotifications()
    {
        Reporter.log("The Notification is received",true);
    }
}
