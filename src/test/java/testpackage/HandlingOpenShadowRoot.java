package testpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HandlingOpenShadowRoot
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

//            driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
//
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//            SearchContext shadowRoot= driver.findElement(By.xpath("//div[@class='my-3']"))
//                    .getShadowRoot();
//
//            shadowRoot.findElement(By.cssSelector("input[placeholder='Enter your username']"))
//                    .sendKeys("JohnDoe");


//            driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
//
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//            Actions action = new Actions(driver);
//
//            action.click(driver.findElement(By.xpath("//h1[text()='Login']")))
//                    .pause(Duration.ofSeconds(1))
//                    .sendKeys(Keys.TAB)
//                    .sendKeys("JohnDoe")
//                    .sendKeys(Keys.TAB)
//                    .sendKeys("StrongPassword")
//                    .sendKeys(Keys.TAB)
//                    .sendKeys(Keys.ENTER)
//                    .perform();


            driver.get("https://demoapps.qspiders.com/ui/shadow/nested?sublist=2");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            org.openqa.selenium.SearchContext shadowRootElement = driver.findElement(By.xpath("//div[@class='shadowOuter']")).getShadowRoot();

            Actions action = new Actions(driver);

            action.click(shadowRootElement.findElement(By.cssSelector("label[for='email']")))
                    .pause(Duration.ofSeconds(2))
                    .sendKeys(Keys.TAB)
                    .sendKeys("John Doe")
                    .perform();


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
