package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPagePOM
{
    @FindBy(xpath = "//button[text()='Checkout']")
    private WebElement continueButton;

    public  CartPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getContinueButton() {
        return continueButton;
    }

    public void clickOnContinueButton()
    {
        getContinueButton().click();
    }

}
