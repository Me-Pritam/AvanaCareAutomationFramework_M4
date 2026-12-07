package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPagePOM
{
    @FindBy(xpath = "//button[text()='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//div[@data-test='inventory-item-name']")
    private WebElement displayedProductName;

    public ProductPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getAddToCartButton() {
        return addToCartButton;
    }

    public WebElement getDisplayedProductName() {
        return displayedProductName;
    }

    public void clickOnAddToCartButton()
    {
        getAddToCartButton().click();
    }

    public String getProductName()
    {
        return getDisplayedProductName().getText();
    }


}
