package baseclasspackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pompackage.*;
import utilitypackage.ActionsUtils;
import utilitypackage.BrowserUtils;
import utilitypackage.PropertyFileUtils;

public class AddingItemByNameBaseClass
{
    public String browser;
    public String url;
    public String email;
    public String password;
    public String desiredProduct;

    public NavBarPOM navBar;
    public LoginPagePOM login;
    public InventoryPagePOM inventory;
    public ProductPagePOM product;
    public CartPagePOM cart;
    public CheckOutStepOnePOM checkOutStepOne;
    public CheckOutStepTwoPOM checkOutStepTwo;

    public BrowserUtils browserUtils;
    public PropertyFileUtils property;
    public ActionsUtils actions;

    public WebDriver driver;

   @BeforeClass
   public void ReadConfigData()
   {
       try
       {
           property = new PropertyFileUtils();

           browser = property.getValueOfKey("browser");
           url = property.getValueOfKey("url");
           email = property.getValueOfKey("email");
           password = property.getValueOfKey("password");
           desiredProduct = property.getValueOfKey("desiredProduct");
       }
       catch (Exception e)
       {
           e.printStackTrace();
       }
   }

   @BeforeClass(dependsOnMethods = "ReadConfigData")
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

   @BeforeClass(dependsOnMethods = "loadUtils")
    public void loadPages()
   {
       login = new LoginPagePOM(driver);
       navBar = new NavBarPOM(driver);
       inventory = new InventoryPagePOM(driver);
       product = new ProductPagePOM(driver);
       cart = new CartPagePOM(driver);
       checkOutStepOne = new CheckOutStepOnePOM(driver);
       checkOutStepTwo = new CheckOutStepTwoPOM(driver);
   }

   @BeforeClass(dependsOnMethods = "loadPages")
    public void doLogIn()
   {
       login.performLogIn(email,password);
   }

   @AfterClass
    public void endExecution()
   {
       browserUtils.closeBrowser();
   }


}
