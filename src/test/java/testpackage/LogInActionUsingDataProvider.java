package testpackage;

import baseclasspackage.AddingItemByNameBaseClass;
import dataproviderpackage.SauceDemoDataProvider;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pompackage.InventoryPagePOM;
import pompackage.LoginPagePOM;
import pompackage.NavBarPOM;
import utilitypackage.ActionsUtils;
import utilitypackage.BrowserUtils;
import utilitypackage.PropertyFileUtils;

public class LogInActionUsingDataProvider extends AddingItemByNameBaseClass
{


    @Test(dataProviderClass = SauceDemoDataProvider.class,dataProvider = "getProductName")
    public void selectDesiredProduct(String productName)
    {
        inventory.selectDesiredProduct(productName);
    }
}
