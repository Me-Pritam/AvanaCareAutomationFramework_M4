package testpackage;

import dataproviderpackage.AnvnaCareDataStorage;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingDataProvider
{
    @Test(dataProviderClass = AnvnaCareDataStorage.class,dataProvider = "ExcelData")
    public void userData(String name, String mail)
    {
        Reporter.log("Language ----> "+name+" Tool ----> "+mail,true);
    }
}
