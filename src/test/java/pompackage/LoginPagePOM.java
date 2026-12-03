package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOM
{
   @FindBy(xpath = "//input[@name='user-name']")
    private WebElement userNameField;

   @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordField;

   @FindBy(xpath = "//input[@id='login-button']")
    private WebElement logInButton;

   public LoginPagePOM(WebDriver driver)
   {
       PageFactory.initElements(driver,this);
   }

    public WebElement getUserNameField() {
        return userNameField;
    }

    public WebElement getPasswordField() {
        return passwordField;
    }

    public WebElement getLogInButton() {
        return logInButton;
    }

    public void performLogIn(String userName,String password)
    {
        getUserNameField().sendKeys(userName);
        getPasswordField().sendKeys(password);
        getLogInButton().click();
    }
}
