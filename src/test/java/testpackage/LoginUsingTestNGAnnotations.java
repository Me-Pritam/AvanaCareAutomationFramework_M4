package testpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pompackage.LoginPagePOM;
import pompackage.NavBarPOM;

import java.time.Duration;

public class LoginUsingTestNGAnnotations
{
    WebDriver driver;

    NavBarPOM navBar;
    LoginPagePOM logInPage;

    @Test
    public void loadInstances()
    {
       driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
    }

    @Test(dependsOnMethods = "loadInstances")
    public void goToLinkAndLoadPage()
    {
       driver.get("https://anvnacare.alwaysdata.net/");
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

       navBar = new NavBarPOM(driver);
       logInPage = new LoginPagePOM(driver);

//       navBar.clickOnLoginButton();
    }

    @Test(dependsOnMethods = "goToLinkAndLoadPage",priority = -1,enabled = false)
    public void doLogIn()
    {
        logInPage.performLogIn("john@gmail.com","StrongPassword@1234");
    }
}
