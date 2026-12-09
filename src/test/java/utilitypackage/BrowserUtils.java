package utilitypackage;

import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BrowserUtils
{
    ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public void openBrowser(String browser)
    {
        switch (browser.toLowerCase())
        {
            case "chrome":
                Map<String,Object> prefs = new HashMap<>();
                prefs.put("profile.password_manager_leak_detection",false);
                ChromeOptions options = new ChromeOptions();
//                options.addArguments("--headless");
                options.setExperimentalOption("prefs",prefs);
                tlDriver.set(new ChromeDriver(options));
                break;

            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;

            case "edge":
                tlDriver.set(new EdgeDriver());
                break;

            default: throw new InvalidArgumentException("Incorrect Browser Name");
        }
    }


    public WebDriver getDriver()
    {
        return  tlDriver.get();
    }

    public void maximizeBrowser()
    {
        getDriver().manage().window().maximize();
    }

    public void openUrl(String url)
    {
        getDriver().get(url);
    }

    public void waitForPageLoad(int time)
    {
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(time));
    }

    public void waitForElementsLoad(int time)
    {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }

    public String getRunningURL()
    {
        return getDriver().getCurrentUrl();
    }

    public void closeBrowser()
    {
        if (getDriver() != null)
        {
            getDriver().quit();
        }
    }

}
