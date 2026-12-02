package testpackage;

import org.testng.annotations.Test;
import pompackage.LoginPagePOM;
import pompackage.NavBarPOM;

public class LogInActionUsingDataProvider
{
    public String browser;
    public String url;
    public String email;
    public String password;

    NavBarPOM navBar;
    LoginPagePOM login;

    @Test
    public void loadInstance()
    {

    }
}
