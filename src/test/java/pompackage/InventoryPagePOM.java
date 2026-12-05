package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class InventoryPagePOM
{
    @FindBy(xpath = "//div[@class='inventory_list']/descendant::div[@class='inventory_item']")
    private List<WebElement> allItemsCards;

    public InventoryPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public List<WebElement> getAllItemsCards() {
        return allItemsCards;
    }

    public void goToDesiredProductPage(String givenProductName)
    {
        for(WebElement productCard : getAllItemsCards())
        {
            WebElement productName= productCard.findElement(By.xpath(".//descendant::div[@class='inventory_item_label']/a"));

            if (productName.getText().equals(givenProductName))
            {
                productName.click();
                break;
            }
        }
    }

    public void selectDesiredProduct(String givenProductName)
    {
        for(WebElement productCard : getAllItemsCards())
        {
            String productName= productCard.findElement(By.xpath("./descendant::div[@class='inventory_item_label']/a")).getText();

            if (productName.equals(givenProductName))
            {
                productCard.findElement(By.xpath("./descendant::button"))
                        .click();
                break;
            }
        }
    }
}
