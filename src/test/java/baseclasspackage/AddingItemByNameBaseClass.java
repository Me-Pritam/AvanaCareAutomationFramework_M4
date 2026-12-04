package baseclasspackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import pompackage.InventoryPagePOM;
import pompackage.LoginPagePOM;
import pompackage.NavBarPOM;
import utilitypackage.ActionsUtils;
import utilitypackage.BrowserUtils;
import utilitypackage.PropertyFileUtils;

public class AddingItemByNameBaseClass
{
    public String browser;
    public String url;
    public String email;
    public String password;

    public NavBarPOM navBar;
    public LoginPagePOM login;
    public InventoryPagePOM inventory;

    public BrowserUtils browserUtils;
    public PropertyFileUtils property;
    public ActionsUtils actions;

    public WebDriver driver;

   @BeforeSuite
   public void ReadConfigData()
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

   @BeforeTest
    public void loadUtils()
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

   @BeforeClass
    public void loadPages()
   {
       login = new LoginPagePOM(driver);
       navBar = new NavBarPOM(driver);
       inventory = new InventoryPagePOM(driver);
   }

   @BeforeClass(dependsOnMethods = "loadPages")
    public void doLogIn()
   {
       login.performLogIn(email,password);
   }


}
