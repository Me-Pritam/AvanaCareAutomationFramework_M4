package testpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pompackage.InventoryPagePOM;
import pompackage.LoginPagePOM;
import pompackage.NavBarPOM;
import utilitypackage.ActionsUtils;
import utilitypackage.BrowserUtils;
import utilitypackage.PropertyFileUtils;

public class LogInActionUsingDataProvider
{
    public String browser;
    public String url;
    public String email;
    public String password;

    NavBarPOM navBar;
    LoginPagePOM login;
    InventoryPagePOM inventory;

    BrowserUtils browserUtils;
    PropertyFileUtils property;
    ActionsUtils actions;

    WebDriver driver;

    @Test
    public void readDataFromConfig()
    {
        try
        {
          property = new PropertyFileUtils();

          browser = property.getValueOfKey("browser");
          url = property.getValueOfKey("url");
          email = property.getValueOfKey("email");
          password = property.getValueOfKey("password");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Test(dependsOnMethods = "readDataFromConfig")
    public void loadInstances()
    {
        browserUtils = new BrowserUtils();
        browserUtils.openBrowser(browser);
        browserUtils.maximizeBrowser();
        browserUtils.waitForPageLoad(10);
        browserUtils.openUrl(url);
        browserUtils.waitForElementsLoad(10);

        driver = browserUtils.getDriver();
        actions = new ActionsUtils(driver);
    }

    @Test(dependsOnMethods = "loadInstances")
    public void loadAllPages()
    {
        login = new LoginPagePOM(driver);
        navBar = new NavBarPOM(driver);
        inventory = new InventoryPagePOM(driver);
    }

    @Test(dependsOnMethods = "loadAllPages")
    public void openApplication()
    {
        login.performLogIn(email,password);
    }

    @Test(dependsOnMethods = "openApplication")
    public void selectDesiredProduct()
    {
        inventory.selectDesiredProduct("Sauce Labs Backpack");
    }
}
