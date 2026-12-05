package testpackage;

import baseclasspackage.AddingItemByNameBaseClass;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddingItemToCartUsingHardAssertion extends AddingItemByNameBaseClass
{

    @Test
    public void verifyInventoryPageIsLoaded()
    {
        Assert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/inventory.html","Inventory Page is not opened");
        Reporter.log("The Inventory Page is opened",true);
    }

    @Test(dependsOnMethods = "verifyInventoryPageIsLoaded")
    public void selectDesiredProductInInventory()
    {
        inventory.goToDesiredProductPage("Sauce Labs Backpack");
    }

    @Test(dependsOnMethods = "selectDesiredProductInInventory")
    public void verifyProductPageIsOpened()
    {
        Assert.assertTrue(browserUtils.getRunningURL().contains("/inventory-item"),"The Desired Product Page is not opened");
        Reporter.log("The Desired Product Page is opened",true);
    }

}
