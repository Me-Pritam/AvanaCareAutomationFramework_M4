package listenerspackage;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.File;
import java.lang.reflect.Field;

public class SauceDemoCustomListenerClass implements ITestListener
{
    @Override
    public void onTestStart(ITestResult result)
    {
        Reporter.log("The Test Method=> "+result.getMethod().getMethodName()+" is started executing",true);
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        Reporter.log("The Test Method=> "+result.getMethod().getMethodName()+" is Successfully Executed",true);
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        try
        {
            Reporter.log("The method=>"+result.getMethod().getMethodName()+" is Failed.",true);

            Object testContext = result.getInstance();

            Field field = testContext.getClass().getField("driver");

            field.setAccessible(true);

            WebDriver convertedDriver = (WebDriver) field.get(testContext);

            TakesScreenshot screenshot = (TakesScreenshot) convertedDriver;

            java.io.File tempFile  = screenshot.getScreenshotAs(OutputType.FILE);

            File srcFile = new File("./ScreenshotFolder/"+result.getMethod().getMethodName()+".png");

            FileHandler.copy(tempFile,srcFile);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }



    }

    @Override
    public void onTestSkipped(ITestResult result)
    {
        Reporter.log("The Test Method=> "+result.getMethod().getMethodName()+" is Skipped",true);
    }

    @Override
    public void onStart(ITestContext context)
    {
        Reporter.log("The Test Suite=> "+context.getName()+" is started Execution",true);
    }

    @Override
    public void onFinish(ITestContext context)
    {
        Reporter.log("The Test Suite=>"+context.getName()+" is finished Execution",true);
    }
}
