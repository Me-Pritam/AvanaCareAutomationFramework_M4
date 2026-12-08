package testpackage;

import baseclasspackage.AddingItemByNameBaseClass;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class EndToEndUsingSoftAssertion extends AddingItemByNameBaseClass
{
    @Test
    public void verifyInventoryPageIsLoaded()
    {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/inventory.html","Inventory Page is not opened");
        Reporter.log("The Inventory Page is opened",true);
        softAssert.assertAll();
    }

    @Test(dependsOnMethods = "verifyInventoryPageIsLoaded")
    public void selectDesiredProductInInventory()
    {
        inventory.goToDesiredProductPage(desiredProduct);
    }

    @Test(dependsOnMethods = "selectDesiredProductInInventory")
    public void verifyProductPageIsOpened()
    {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertFalse(browserUtils.getRunningURL().contains("/inventory-item"),"The Desired Product Page is not opened");
        Reporter.log("The Desired Product Page is opened",true);
//        softAssert.assertAll();
    }

    @Test(dependsOnMethods = "verifyProductPageIsOpened")
    public void verifyProductNameIsSame()
    {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(product.getProductName(),desiredProduct,"In Product Page the Product name is different");
        Reporter.log("In the Product Page the Desired Product name is Same",true);
        softAssert.assertAll();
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

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/cart.html","Cart Page is not Opened");
        Reporter.log("The Cart Page is opened",true);
        softAssert.assertAll();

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
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/checkout-step-one.html","CheckOutStepOnePage is not opened");
        Reporter.log("CheckOutStepOnePage is opened",true);
        softAssert.assertAll();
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
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(browserUtils.getRunningURL(),"https://www.saucedemo.com/checkout-step-two.html","The CheckOutStepTwoPage is not opened");
        Reporter.log("The CheckOutStepTwoPage is opened",true);
        softAssert.assertAll();
    }

    @Test(dependsOnMethods = "verifyCheckOutStepTwoPageIsOpened")
    public void finishPurchasing()
    {
        actions.clickOnElement(checkOutStepTwo.getFinishButton());
    }
}
