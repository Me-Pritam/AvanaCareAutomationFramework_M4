package testpackage;

import baseclasspackage.AddingItemByNameBaseClass;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddingItemToCartUsingHardAssertion extends AddingItemByNameBaseClass
{
    WebDriver driver;


    @Test
    public void verifyInventoryPageIsLoaded()
    {
        this.driver = driver;

        Assert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/inventory.html","Inventory Page is not opened");
        Reporter.log("The Inventory Page is opened",true);
    }

    @Test(dependsOnMethods = "verifyInventoryPageIsLoaded")
    public void selectDesiredProductInInventory()
    {
        inventory.goToDesiredProductPage(desiredProduct);
    }

    @Test(dependsOnMethods = "selectDesiredProductInInventory")
    public void verifyProductPageIsOpened()
    {
        Assert.assertTrue(browserUtils.getRunningURL().contains("/inventory-item"),"The Desired Product Page is not opened");
        Reporter.log("The Desired Product Page is opened",true);
    }

    @Test(dependsOnMethods = "verifyProductPageIsOpened")
    public void verifyProductNameIsSame()
    {
        Assert.assertEquals(product.getProductName(),desiredProduct,"In Product Page the Product name is different");
        Reporter.log("In the Product Page the Desired Product name is Same",true);
    }

    @Test(dependsOnMethods ="verifyProductNameIsSame" )
    public void addDesiredItemToCart()
    {
        product.clickOnAddToCartButton();
    }

    @Test(dependsOnMethods = "addDesiredItemToCart")
    public void goToCartPage()
    {
        actions.clickOnElement(navBar.getShoppingCartContainer());
    }

    @Test(dependsOnMethods = "goToCartPage")
    public void verifyCartPageIsOpened()
    {
//        Assert.fail("Failed Intentionally");

        Assert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/cart.html","Cart Page is not Opened");
        Reporter.log("The Cart Page is opened",true);

    }

    @Test(dependsOnMethods ="verifyCartPageIsOpened" )
    public void gotoCheckOutStepOnePage()
    {
        cart.clickOnContinueButton();
        Reporter.log("Clicked on CheckOut Button",true);
    }

    @Test(dependsOnMethods = "gotoCheckOutStepOnePage")
    public void verifyCheckOutStepOnePageIsOpened()
    {
        Assert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/checkout-step-one.html","CheckOutStepOnePage is not opened");
        Reporter.log("CheckOutStepOnePage is opened",true);
    }

    @Test(dependsOnMethods = "verifyCheckOutStepOnePageIsOpened")
    public void fillDetails()
    {
        actions.writeInInputField(checkOutStepOne.getFirstNameField(),"First");
        actions.writeInInputField(checkOutStepOne.getLastNameField(),"Last");
        actions.writeInInputField(checkOutStepOne.getZipcodeField(),"998877");
        actions.clickOnElement(checkOutStepOne.getContinueButton());
    }

    @Test(dependsOnMethods = "fillDetails")
    public void verifyCheckOutStepTwoPageIsOpened()
    {
        Assert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/checkout-step-two.html","The CheckOutStepTwoPage is not opened");
        Reporter.log("The CheckOutStepTwoPage is opened",true);
    }

    @Test(dependsOnMethods = "verifyCheckOutStepTwoPageIsOpened")
    public void finishPurchasing()
    {
        actions.clickOnElement(checkOutStepTwo.getFinishButton());
    }


}
